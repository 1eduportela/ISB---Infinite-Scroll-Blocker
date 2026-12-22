package com.eduportela.isb;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BlockListTest {

    @Test
    public void bloqueaLasCuatroRedesYSusSubdominios() {
        for (String host : new String[]{"x.com", "www.x.com", "X.COM", "api.twitter.com",
                "www.instagram.com", "scontent.cdninstagram.com", "www.tiktok.com",
                "m.youtube.com", "youtu.be", "r1---sn-abc.googlevideo.com",
                "youtubei.googleapis.com"}) {
            assertTrue(host, BlockList.isDomainBlocked(host));
        }
    }

    @Test
    public void noBloqueaDominiosParecidosNiAjenos() {
        for (String host : new String[]{"netflix.com", "notx.com", "x.com.ejemplo.org", "com", "",
                "maps.googleapis.com", "www.google.com", "web.whatsapp.com"}) {
            assertFalse(host, BlockList.isDomainBlocked(host));
        }
    }

    @Test
    public void elManifiestoDeclaraLasMismasApps() throws Exception {
        String manifest = new String(Files.readAllBytes(
                Paths.get("src/main/AndroidManifest.xml")), StandardCharsets.UTF_8);
        Matcher matcher = Pattern.compile("<package android:name=\"([^\"]+)\"").matcher(manifest);
        Set<String> declared = new HashSet<>();
        while (matcher.find()) {
            declared.add(matcher.group(1));
        }
        assertEquals(BlockList.PACKAGES, declared);
    }
}
