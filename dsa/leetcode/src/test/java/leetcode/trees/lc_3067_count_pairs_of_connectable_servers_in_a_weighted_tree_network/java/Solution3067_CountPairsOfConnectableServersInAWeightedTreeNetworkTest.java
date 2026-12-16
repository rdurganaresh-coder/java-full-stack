package leetcode.trees.lc_3067_count_pairs_of_connectable_servers_in_a_weighted_tree_network.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetwork}.
 * Problem: Count Pairs of Connectable Servers in a Weighted Tree Network - https://leetcode.com/problems/count-pairs-of-connectable-servers-in-a-weighted-tree-network/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetworkTest {

    private final Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetwork solution = new Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetwork();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1,1],[1,2,5],[2,3,13],[3,4,9],[4,5,2]], signalSpeed = 1
        // Output: [0,4,6,6,4,0]
        int[][] edges = new int[][]{{0, 1, 1}, {1, 2, 5}, {2, 3, 13}, {3, 4, 9}, {4, 5, 2}};
        int signalSpeed = 1;
        int[] expected = new int[]{0, 4, 6, 6, 4, 0};

        int[] actual = solution.countPairsOfConnectableServers(edges, signalSpeed);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,6,3],[6,5,3],[0,3,1],[3,2,7],[3,1,6],[3,4,2]], signalSpeed = 3
        // Output: [2,0,0,0,0,0,2]
        int[][] edges = new int[][]{{0, 6, 3}, {6, 5, 3}, {0, 3, 1}, {3, 2, 7}, {3, 1, 6}, {3, 4, 2}};
        int signalSpeed = 3;
        int[] expected = new int[]{2, 0, 0, 0, 0, 0, 2};

        int[] actual = solution.countPairsOfConnectableServers(edges, signalSpeed);

        assertArrayEquals(expected, actual);
    }
}
