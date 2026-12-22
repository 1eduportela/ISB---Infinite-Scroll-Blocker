package com.eduportela.isb;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;

public class DnsPacketTest {

    private static byte[] dnsQuery(String host) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] header = {0x12, 0x34, 0x01, 0x00, 0, 1, 0, 0, 0, 0, 0, 0};
        out.write(header, 0, header.length);
        for (String label : host.split("\\.")) {
            out.write(label.length());
            out.write(label.getBytes(StandardCharsets.US_ASCII), 0, label.length());
        }
        byte[] tail = {0, 0, 1, 0, 1};
        out.write(tail, 0, tail.length);
        return out.toByteArray();
    }

    private static byte[] ipPacket(byte[] dns) {
        byte[] p = new byte[28 + dns.length];
        p[0] = 0x45;
        p[2] = (byte) (p.length >>> 8);
        p[3] = (byte) p.length;
        p[9] = 17;
        System.arraycopy(new byte[]{10, 111, (byte) 222, 1, 10, 111, (byte) 222, 2}, 0, p, 12, 8);
        p[20] = (byte) 0xC0;
        p[21] = 0x01;
        p[23] = 53;
        p[24] = (byte) ((8 + dns.length) >>> 8);
        p[25] = (byte) (8 + dns.length);
        System.arraycopy(dns, 0, p, 28, dns.length);
        return p;
    }

    @Test
    public void leeElDominioConsultado() {
        byte[] dns = dnsQuery("www.instagram.com");
        byte[] ip = ipPacket(dns);
        DnsPacket packet = DnsPacket.parse(ip, ip.length);
        assertNotNull(packet);
        assertEquals("www.instagram.com", packet.host);
        assertArrayEquals(dns, packet.query);
    }

    @Test
    public void laRespuestaBloqueadaVuelveAlOrigen() {
        byte[] ip = ipPacket(dnsQuery("x.com"));
        byte[] r = DnsPacket.parse(ip, ip.length).blockedResponse();

        assertEquals(r.length, DnsPacket.u16(r, 2));
        assertArrayEquals(Arrays.copyOfRange(ip, 16, 20), Arrays.copyOfRange(r, 12, 16));
        assertArrayEquals(Arrays.copyOfRange(ip, 12, 16), Arrays.copyOfRange(r, 16, 20));
        assertEquals(53, DnsPacket.u16(r, 20));
        assertEquals(0xC001, DnsPacket.u16(r, 22));
        assertEquals(0x1234, DnsPacket.u16(r, 28));
        assertEquals("respuesta con código NXDOMAIN", 0x8183, DnsPacket.u16(r, 30));

        int sum = 0;
        for (int i = 0; i < 20; i += 2) {
            sum += DnsPacket.u16(r, i);
        }
        assertEquals("suma de control IP", 0xFFFF, (sum & 0xFFFF) + (sum >>> 16));
    }

    @Test
    public void ignoraPaquetesQueNoSonConsultas() {
        byte[] tcp = ipPacket(dnsQuery("x.com"));
        tcp[9] = 6;
        assertNull(DnsPacket.parse(tcp, tcp.length));
        byte[] otherPort = ipPacket(dnsQuery("x.com"));
        otherPort[23] = 80;
        assertNull(DnsPacket.parse(otherPort, otherPort.length));
        byte[] ipv6 = ipPacket(dnsQuery("x.com"));
        ipv6[0] = 0x60;
        assertNull(DnsPacket.parse(ipv6, ipv6.length));
    }

    @Test
    public void unPaqueteDanadoNoProvocaErrores() {
        byte[] valid = ipPacket(dnsQuery("www.youtube.com"));
        for (int length = 0; length < valid.length; length++) {
            assertNull(DnsPacket.parse(Arrays.copyOf(valid, length), length));
        }
        Random random = new Random(1);
        for (int i = 0; i < 200_000; i++) {
            byte[] p = valid.clone();
            for (int j = 0; j < 4; j++) {
                p[random.nextInt(p.length)] = (byte) random.nextInt();
            }
            DnsPacket packet = DnsPacket.parse(p, p.length);
            if (packet != null) {
                packet.blockedResponse();
            }
        }
    }
}
