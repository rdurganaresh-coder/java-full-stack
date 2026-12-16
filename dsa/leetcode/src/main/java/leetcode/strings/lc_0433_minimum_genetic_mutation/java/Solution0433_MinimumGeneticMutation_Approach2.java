package leetcode.strings.lc_0433_minimum_genetic_mutation.java;

// Problem: Minimum Genetic Mutation
// Approach 2/2: 🧬 If You Know BFS, You Already Know This Problem | Here's Why
// Source: https://leetcode.com/problems/minimum-genetic-mutation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #433 - Minimum Genetic Mutation (Medium)
 *
 * A gene string can be represented by an 8-character long string, with choices from 'A', 'C', 'G', and 'T'.
 *
 * Suppose we need to investigate a mutation from a gene string startGene to a gene string endGene where one
 * mutation is defined as one single character changed in the gene string.
 *
 * - For example, "AACCGGTT" --> "AACCGGTA" is one mutation.
 *
 * There is also a gene bank bank that records all the valid gene mutations. A gene must be in bank to make
 * it a valid gene string.
 *
 * Given the two gene strings startGene and endGene and the gene bank bank, return the minimum number of
 * mutations needed to mutate from startGene to endGene. If there is no such a mutation, return -1.
 *
 * Note that the starting point is assumed to be valid, so it might not be included in the bank.
 *
 * Example 1:
 *
 * Input: startGene = "AACCGGTT", endGene = "AACCGGTA", bank = ["AACCGGTA"]
 * Output: 1
 *
 * Example 2:
 *
 * Input: startGene = "AACCGGTT", endGene = "AAACGGTA", bank = ["AACCGGTA","AACCGCTA","AAACGGTA"]
 * Output: 2
 *
 * Constraints:
 *
 * - 0 <= bank.length <= 10
 *
 * - startGene.length == endGene.length == bank[i].length == 8
 *
 * - startGene, endGene, and bank[i] consist of only the characters ['A', 'C', 'G', 'T'].
 */
public class Solution0433_MinimumGeneticMutation_Approach2 {
    public int minMutation(String startGene, String endGene, String[] bank) {
        // 📌 STEP 1: Build gene bank set for O(1) lookup
        Set<String> geneBank = new HashSet<>(Arrays.asList(bank));
        
        // Early exit: if target doesn't exist, impossible!
        if (!geneBank.contains(endGene)) {
            return -1;
        }

        char[] mutations = {'A', 'C', 'G', 'T'};
        int mutationCount = 0;
        
        // 📌 STEP 2: BFS Setup
        Queue<String> queue = new LinkedList<>();
        queue.add(startGene);
        
        // 📌 STEP 3: Level-by-level BFS
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            
            for (int i = 0; i < levelSize; i++) {
                String gene = queue.poll();
                
                // Found the target!
                if (gene.equals(endGene)) {
                    return mutationCount;
                }

                // 📌 STEP 4: Try all possible single-char mutations
                StringBuilder currGene = new StringBuilder(gene);
                for (int index = 0; index < 8; index++) {
                    char original = currGene.charAt(index);
                    
                    for (char mutation : mutations) {
                        currGene.setCharAt(index, mutation);
                        String nextGene = currGene.toString();
                        
                        // Valid mutation found in bank?
                        if (geneBank.contains(nextGene)) {
                            queue.add(nextGene);
                            geneBank.remove(nextGene); // Mark as visited
                        }
                    }
                    currGene.setCharAt(index, original); // Restore
                }
            }
            mutationCount++; // Completed one level = one mutation
        }

        return -1; // No path found
    }
}
