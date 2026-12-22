package com.eduportela.isb;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/** Consulta DNS dentro de un paquete IPv4/UDP. No depende de Android. */
final class DnsPacket {

    private static final int UDP_HEADER = 8;
    private static final int DNS_HEADER = 12;
    private static final int IP_HEADER = 20;

    /** Mensaje DNS, sin cabeceras IP ni UDP. */
    final byte[] query;
    /** Dominio consultado. */
    final String host;

    private final byte[] source;
    private final byte[] destination;
    private final int sourcePort;
    private final int questionEnd;

    private DnsPacket(byte[] query, String host, int questionEnd,
                      byte[] source, byte[] destination, int sourcePort) {
        this.query = query;
        this.host = host;
        this.questionEnd = questionEnd;
        this.source = source;
        this.destination = destination;
        this.sourcePort = sourcePort;
    }

    /** Devuelve null si el paquete no es una consulta DNS válida por UDP. */
    static DnsPacket parse(byte[] p, int length) {
        if (length < IP_HEADER || (p[0] & 0xF0) != 0x40) {
            return null;
        }
        int ipHeader = (p[0] & 0x0F) * 4;
        int total = u16(p, 2);
        boolean fragmented = (u16(p, 6) & 0x3FFF) != 0;
        if (ipHeader < IP_HEADER || total > length || p[9] != 17 || fragmented
                || total < ipHeader + UDP_HEADER + DNS_HEADER) {
            return null;
        }
        int udpLength = u16(p, ipHeader + 4);
        if (u16(p, ipHeader + 2) != 53 || udpLength < UDP_HEADER + DNS_HEADER
                || ipHeader + udpLength > total) {
            return null;
        }
        byte[] dns = Arrays.copyOfRange(p, ipHeader + UDP_HEADER, ipHeader + udpLength);
        boolean isResponse = (dns[2] & 0x80) != 0;
        if (isResponse || u16(dns, 4) != 1) {
            return null;
        }

        StringBuilder name = new StringBuilder();
        int pos = DNS_HEADER;
        while (true) {
            if (pos >= dns.length) {
                return null;
            }
            int label = dns[pos++] & 0xFF;
            if (label == 0) {
                break;
            }
            if (label > 63 || pos + label > dns.length || name.length() + label > 254) {
                return null;
            }
            if (name.length() > 0) {
                name.append('.');
            }
            name.append(new String(dns, pos, label, StandardCharsets.ISO_8859_1));
            pos += label;
        }
        int questionEnd = pos + 4;
        if (questionEnd > dns.length) {
            return null;
        }
        return new DnsPacket(dns, name.toString(), questionEnd,
                Arrays.copyOfRange(p, 12, 16), Arrays.copyOfRange(p, 16, 20), u16(p, ipHeader));
    }

    /** Respuesta "ese dominio no existe". */
    byte[] blockedResponse() {
        return errorResponse(3);
    }

    /** Respuesta "fallo del servidor", para que la app no se quede esperando. */
    byte[] failureResponse() {
        return errorResponse(2);
    }

    private byte[] errorResponse(int code) {
        byte[] dns = Arrays.copyOf(query, questionEnd);
        dns[2] = (byte) (0x80 | (query[2] & 0x79));
        dns[3] = (byte) (0x80 | code);
        Arrays.fill(dns, 6, DNS_HEADER, (byte) 0);
        return wrap(dns, dns.length);
    }

    /** Envuelve una respuesta DNS en el paquete IPv4/UDP de vuelta. */
    byte[] wrap(byte[] dns, int length) {
        byte[] p = new byte[IP_HEADER + UDP_HEADER + length];
        p[0] = 0x45;
        put16(p, 2, p.length);
        put16(p, 6, 0x4000);
        p[8] = 64;
        p[9] = 17;
        System.arraycopy(destination, 0, p, 12, 4);
        System.arraycopy(source, 0, p, 16, 4);
        put16(p, 10, ipChecksum(p));
        put16(p, 20, 53);
        put16(p, 22, sourcePort);
        put16(p, 24, UDP_HEADER + length);
        // Suma UDP a cero: opcional en IPv4.
        System.arraycopy(dns, 0, p, IP_HEADER + UDP_HEADER, length);
        return p;
    }

    private static int ipChecksum(byte[] p) {
        int sum = 0;
        for (int i = 0; i < IP_HEADER; i += 2) {
            sum += u16(p, i);
        }
        while (sum > 0xFFFF) {
            sum = (sum & 0xFFFF) + (sum >>> 16);
        }
        return ~sum & 0xFFFF;
    }

    static int u16(byte[] p, int at) {
        return (p[at] & 0xFF) << 8 | (p[at + 1] & 0xFF);
    }

    private static void put16(byte[] p, int at, int value) {
        p[at] = (byte) (value >>> 8);
        p[at + 1] = (byte) value;
    }
}
