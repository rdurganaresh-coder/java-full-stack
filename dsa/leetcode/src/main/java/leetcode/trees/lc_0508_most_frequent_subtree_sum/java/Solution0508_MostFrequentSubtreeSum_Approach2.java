package leetcode.trees.lc_0508_most_frequent_subtree_sum.java;

// Problem: Most Frequent Subtree Sum
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/most-frequent-subtree-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #508 - Most Frequent Subtree Sum (Medium)
 *
 * Given the root of a binary tree, return the most frequent subtree sum. If there is a tie, return all the
 * values with the highest frequency in any order.
 *
 * The subtree sum of a node is defined as the sum of all the node values formed by the subtree rooted at
 * that node (including the node itself).
 *
 * Example 1:
 *
 * Input: root = [5,2,-3]
 * Output: [2,-3,4]
 *
 * Example 2:
 *
 * Input: root = [5,2,-5]
 * Output: [2]
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 *
 * - -10^5 <= Node.val <= 10^5
 */
public class Solution0508_MostFrequentSubtreeSum_Approach2 {
    private HashMap<Integer, Integer> sumFreq = new HashMap<Integer, Integer>();
    private Integer maxFreq = 0;
    
    private int subtreeSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        
        // Get left and right subtree's sum.
        int leftSubtreeSum = subtreeSum(root.left);
        int rightSubtreeSum = subtreeSum(root.right);

        // Use child's tree's sums to get current root's tree's sum
        int currSum = root.val + leftSubtreeSum + rightSubtreeSum;
        
        sumFreq.put(currSum, sumFreq.getOrDefault(currSum, 0) + 1);
        maxFreq = Math.max(maxFreq, sumFreq.get(currSum));
        return currSum;
    }
    
    public int[] findFrequentTreeSum(TreeNode root) {
        // Traverse on all nodes one by one, and find it's tree's sum.
        subtreeSum(root);
        
        List<Integer> ansList = new ArrayList<Integer>(); 
        for (Map.Entry<Integer, Integer> mapElement : sumFreq.entrySet()) {
            Integer sum = mapElement.getKey();
            Integer freq = mapElement.getValue();
            
            if (freq == maxFreq) {
                ansList.add(sum);
            }
        }
        
        int maxFreqSums[] = new int[ansList.size()];
        for (int i = 0; i < ansList.size(); i++) {
            maxFreqSums[i] =  ansList.get(i).intValue();
        }
        
        return maxFreqSums;
    }
}
