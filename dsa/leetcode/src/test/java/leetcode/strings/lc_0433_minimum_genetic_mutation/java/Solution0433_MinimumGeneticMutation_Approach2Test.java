package leetcode.strings.lc_0433_minimum_genetic_mutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0433_MinimumGeneticMutation_Approach2}.
 * Problem: Minimum Genetic Mutation - https://leetcode.com/problems/minimum-genetic-mutation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0433_MinimumGeneticMutation_Approach2Test {

    private final Solution0433_MinimumGeneticMutation_Approach2 solution = new Solution0433_MinimumGeneticMutation_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  startGene = "AACCGGTT", endGene = "AACCGGTA", bank = ["AACCGGTA"]
        // Output: 1
        String startGene = "AACCGGTT";
        String endGene = "AACCGGTA";
        String[] bank = new String[]{"AACCGGTA"};
        int expected = 1;

        int actual = solution.minMutation(startGene, endGene, bank);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  startGene = "AACCGGTT", endGene = "AAACGGTA", bank = ["AACCGGTA","AACCGCTA","AAACGGTA"]
        // Output: 2
        String startGene = "AACCGGTT";
        String endGene = "AAACGGTA";
        String[] bank = new String[]{"AACCGGTA", "AACCGCTA", "AAACGGTA"};
        int expected = 2;

        int actual = solution.minMutation(startGene, endGene, bank);

        assertEquals(expected, actual);
    }
}
