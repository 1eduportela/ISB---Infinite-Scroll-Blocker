package com.eduportela.isb;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/** Única fuente de apps y dominios bloqueados. */
final class BlockList {

    static final Set<String> PACKAGES = setOf(
            // X
            "com.twitter.android",
            "com.twitter.android.lite",
            // Instagram
            "com.instagram.android",
            "com.instagram.lite",
            // TikTok
            "com.zhiliaoapp.musically",
            "com.zhiliaoapp.musically.go",
            "com.ss.android.ugc.trill",
            // YouTube
            "com.google.android.youtube");

    private static final Set<String> DOMAINS = setOf(
            // X
            "x.com", "twitter.com", "twimg.com",
            // Instagram
            "instagram.com", "cdninstagram.com", "ig.me",
            // TikTok
            "tiktok.com", "tiktokv.com", "tiktokcdn.com", "tiktokcdn-eu.com",
            // YouTube
            "youtube.com", "youtu.be", "youtube-nocookie.com", "ytimg.com",
            "googlevideo.com", "youtubei.googleapis.com",
            // Pide a Firefox que no active por su cuenta el DNS cifrado
            "use-application-dns.net",
            // DNS cifrado de los navegadores, que evitaría el filtro
            "dns.google", "cloudflare-dns.com", "dns.quad9.net",
            "doh.opendns.com", "dns.nextdns.io", "dns.adguard-dns.com");

    private BlockList() {
    }

    /** Bloquea el dominio exacto y sus subdominios, nunca coincidencias parciales. */
    static boolean isDomainBlocked(String host) {
        String name = host.toLowerCase(Locale.ROOT);
        while (true) {
            if (DOMAINS.contains(name)) {
                return true;
            }
            int dot = name.indexOf('.');
            if (dot < 0) {
                return false;
            }
            name = name.substring(dot + 1);
        }
    }

    private static Set<String> setOf(String... values) {
        return Collections.unmodifiableSet(new HashSet<>(Arrays.asList(values)));
    }
}
