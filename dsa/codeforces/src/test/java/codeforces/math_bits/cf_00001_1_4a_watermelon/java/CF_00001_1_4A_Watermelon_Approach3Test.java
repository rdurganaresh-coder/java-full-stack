package codeforces.math_bits.cf_00001_1_4a_watermelon.java;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class CF_00001_1_4A_Watermelon_Approach3Test {

    @Test
    void example1() throws Exception {
        check("8\n", "YES");
    }

    private static void check(String input, String expected) throws Exception {
        Process p = new ProcessBuilder(System.getProperty("java.home") + "/bin/java",
                "-cp", System.getProperty("java.class.path"), CF_00001_1_4A_Watermelon_Approach3.class.getName())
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
