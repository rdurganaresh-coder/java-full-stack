package leetcode.strings.lc_1487_making_file_names_unique.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1487_MakingFileNamesUnique}.
 * Problem: Making File Names Unique - https://leetcode.com/problems/making-file-names-unique/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1487_MakingFileNamesUniqueTest {

    private final Solution1487_MakingFileNamesUnique solution = new Solution1487_MakingFileNamesUnique();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  names = ["pes","fifa","gta","pes(2019)"]
        // Output: ["pes","fifa","gta","pes(2019)"]
        String[] names = new String[]{"pes", "fifa", "gta", "pes(2019)"};
        String[] expected = new String[]{"pes", "fifa", "gta", "pes(2019)"};

        String[] actual = solution.getFolderNames(names);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  names = ["gta","gta(1)","gta","avalon"]
        // Output: ["gta","gta(1)","gta(2)","avalon"]
        String[] names = new String[]{"gta", "gta(1)", "gta", "avalon"};
        String[] expected = new String[]{"gta", "gta(1)", "gta(2)", "avalon"};

        String[] actual = solution.getFolderNames(names);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  names = ["onepiece","onepiece(1)","onepiece(2)","onepiece(3)","onepiece"]
        // Output: ["onepiece","onepiece(1)","onepiece(2)","onepiece(3)","onepiece(4)"]
        String[] names = new String[]{"onepiece", "onepiece(1)", "onepiece(2)", "onepiece(3)", "onepiece"};
        String[] expected = new String[]{"onepiece", "onepiece(1)", "onepiece(2)", "onepiece(3)", "onepiece(4)"};

        String[] actual = solution.getFolderNames(names);

        assertArrayEquals(expected, actual);
    }
}
