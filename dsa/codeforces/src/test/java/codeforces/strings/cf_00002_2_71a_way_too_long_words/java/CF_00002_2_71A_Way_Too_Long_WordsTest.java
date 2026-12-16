package codeforces.strings.cf_00002_2_71a_way_too_long_words.java;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class CF_00002_2_71A_Way_Too_Long_WordsTest {

    @Test
    void example1() throws Exception {
        check("4\nword\nlocalization\ninternationalization\npneumonoultramicroscopicsilicovolcanoconiosis\n", "word\nl10n\ni18n\np43s");
    }

    private static void check(String input, String expected) throws Exception {
        Process p = new ProcessBuilder(System.getProperty("java.home") + "/bin/java",
                "-cp", System.getProperty("java.class.path"), CF_00002_2_71A_Way_Too_Long_Words.class.getName())
                .redirectError(ProcessBuilder.Redirect.INHERIT).start();
        p.getOutputStream().write(input.getBytes(StandardCharsets.UTF_8));
        p.getOutputStream().close();
        String actual = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        assertEquals(0, p.waitFor());
        assertEquals(normalize(expected), normalize(actual));
    }

    private static String normalize(String s) {
        return s.replaceAll("[ \\t\\r]+(?=\\n|$)", "").strip();
    }
}
