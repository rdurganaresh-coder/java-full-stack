package leetcode.strings.lc_0433_minimum_genetic_mutation.java;

// Problem: Minimum Genetic Mutation
// Approach 1/2: JAVA easy to understand approach: beats 100% of other submissions' runtime.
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
public class Solution0433_MinimumGeneticMutation_Approach1 {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Map<String, Integer> map = new HashMap<>();
        for(String s : bank){
            map.put(s, -1);
        }
        map.put(startGene, 0);
        Queue<String> queue = new LinkedList<>();
        queue.offer(startGene);
        while(!queue.isEmpty()){
            String curr = queue.poll();
            int numOfMutations = map.get(curr);
            if(curr.equals(endGene)){
                return numOfMutations;
            }

            for(String s : bank){
                if(map.get(s) == -1 && numOfDifferences(curr, s) == 1){
                    map.put(s, numOfMutations +1);
                    queue.offer(s);
                }
            }
        }
        return -1;
    }

    public static int numOfDifferences(String s1, String s2){
        char[] chars1 = s1.toCharArray();
        char[] chars2 = s2.toCharArray();
        int numOfDifferences = 0;
        for(int i = 0; i < s1.length(); i++){
            if (chars1[i] != chars2[i])
                numOfDifferences++;
        }
        return numOfDifferences;
    }
}
