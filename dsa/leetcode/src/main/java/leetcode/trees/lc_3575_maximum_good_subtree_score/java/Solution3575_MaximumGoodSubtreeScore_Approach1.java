package leetcode.trees.lc_3575_maximum_good_subtree_score.java;

// Problem: Maximum Good Subtree Score
// Approach 1/3: [JAVA] Bitmask + DP
// Source: https://leetcode.com/problems/maximum-good-subtree-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3575 - Maximum Good Subtree Score (Hard)
 *
 * You are given an undirected tree rooted at node 0 with n nodes numbered from 0 to n - 1. Each node i has
 * an integer value vals[i], and its parent is given by par[i].
 *
 * A subset of nodes within the subtree of a node is called good if every digit from 0 to 9 appears at most
 * once in the decimal representation of the values of the selected nodes.
 *
 * The score of a good subset is the sum of the values of its nodes.
 *
 * Define an array maxScore of length n, where maxScore[u] represents the maximum possible sum of values of
 * a good subset of nodes that belong to the subtree rooted at node u, including u itself and all its
 * descendants.
 *
 * Return the sum of all values in maxScore.
 *
 * Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: vals = [2,3], par = [-1,0]
 *
 * Output: 8
 *
 * Explanation:
 *
 * - The subtree rooted at node 0 includes nodes {0, 1}. The subset {2, 3} is good as the digits 2 and 3
 * appear only once. The score of this subset is 2 + 3 = 5.
 *
 * - The subtree rooted at node 1 includes only node {1}. The subset {3} is good. The score of this subset is 3.
 *
 * - The maxScore array is [5, 3], and the sum of all values in maxScore is 5 + 3 = 8. Thus, the answer is 8.
 *
 * Example 2:
 *
 * Input: vals = [1,5,2], par = [-1,0,0]
 *
 * Output: 15
 *
 * Explanation:
 *
 * - The subtree rooted at node 0 includes nodes {0, 1, 2}. The subset {1, 5, 2} is good as the digits 1, 5
 * and 2 appear only once. The score of this subset is 1 + 5 + 2 = 8.
 *
 * - The subtree rooted at node 1 includes only node {1}. The subset {5} is good. The score of this subset is 5.
 *
 * - The subtree rooted at node 2 includes only node {2}. The subset {2} is good. The score of this subset is 2.
 *
 * - The maxScore array is [8, 5, 2], and the sum of all values in maxScore is 8 + 5 + 2 = 15. Thus, the
 * answer is 15.
 *
 * Example 3:
 *
 * Input: vals = [34,1,2], par = [-1,0,1]
 *
 * Output: 42
 *
 * Explanation:
 *
 * - The subtree rooted at node 0 includes nodes {0, 1, 2}. The subset {34, 1, 2} is good as the digits 3,
 * 4, 1 and 2 appear only once. The score of this subset is 34 + 1 + 2 = 37.
 *
 * - The subtree rooted at node 1 includes node {1, 2}. The subset {1, 2} is good as the digits 1 and 2
 * appear only once. The score of this subset is 1 + 2 = 3.
 *
 * - The subtree rooted at node 2 includes only node {2}. The subset {2} is good. The score of this subset is 2.
 *
 * - The maxScore array is [37, 3, 2], and the sum of all values in maxScore is 37 + 3 + 2 = 42. Thus, the
 * answer is 42.
 *
 * Example 4:
 *
 * Input: vals = [3,22,5], par = [-1,0,1]
 *
 * Output: 18
 *
 * Explanation:
 *
 * - The subtree rooted at node 0 includes nodes {0, 1, 2}. The subset {3, 22, 5} is not good, as digit 2
 * appears twice. Therefore, the subset {3, 5} is valid. The score of this subset is 3 + 5 = 8.
 *
 * - The subtree rooted at node 1 includes nodes {1, 2}. The subset {22, 5} is not good, as digit 2 appears
 * twice. Therefore, the subset {5} is valid. The score of this subset is 5.
 *
 * - The subtree rooted at node 2 includes {2}. The subset {5} is good. The score of this subset is 5.
 *
 * - The maxScore array is [8, 5, 5], and the sum of all values in maxScore is 8 + 5 + 5 = 18. Thus, the
 * answer is 18.
 *
 * Constraints:
 *
 * - 1 <= n == vals.length <= 500
 *
 * - 1 <= vals[i] <= 10^9
 *
 * - par.length == n
 *
 * - par[0] == -1
 *
 * - 0 <= par[i] < n for i in [1, n - 1]
 *
 * - The input is generated such that the parent array par represents a valid tree.
 */
public class Solution3575_MaximumGoodSubtreeScore_Approach1 {

    static int mod = 1_000_000_007 ;

    public int goodSubtreeSum(int[] vals, int[] par) {

        /*
            Complexity Analysis:
            --------------------
            Time Complexity:
                → Building the adjacency list: O(n).
                → DFS traversal over all nodes: O(n).
                → For each subtree, `calcMaxScore` is called.
                   - Each call runs in O(m * 2^10), where m = size of the subtree.
                   - Since digit space is only 10, the DP is bounded by 1024 states.
                → Overall: O(n * m * 2^10). In practice, efficient since mask space is small.

            Space Complexity:
                → Tree adjacency list: O(n).
                → Recursive DFS stack: O(n).
                → DP array in `calcMaxScore`: O(2^10) = O(1024).
                → Extra lists for collecting subtree nodes: O(n).
                → Overall: O(n).

            -------------------------------------------------------------------------
            Note:
            -----
            I always write my solutions in this narrative + editorial style because:
            1. It makes my reasoning explicit (tree building, subtree collection, digit masking).
            2. Helps me ensure I haven’t missed any base cases (e.g., duplicate digits).
            3. Turns the solution into a mini-editorial that can help others.
            4. Easier to revisit and extend (e.g., if digit-space increases beyond 0–9).
            
            If this helped, please consider giving it an upvote ❤️ 
            so others can benefit too!

            -------------------------------------------------------------------------
            Intuition:
            ----------
            We are given a rooted tree with values at each node.
            For each subtree:
                - Collect all node values inside it.
                - Select a subset of these values such that 
                  no two numbers share the same digit.
                - Compute the maximum possible sum for that subtree.

            The final answer = sum of maximum scores across all subtrees.

            -------------------------------------------------------------------------
            Approach:
            ---------
            1. Build an adjacency list from the `par[]` array.
            2. Run DFS from the root:
                → Collect all values in the current subtree.
                → Compute `calcMaxScore` on this list.
                → Add the result to the global answer.
            3. `calcMaxScore` uses DP + bitmasking:
                → Each mask (10 bits) represents which digits are used.
                → dp[mask] stores the maximum sum achievable with that digit set.
                → For each number:
                    - If its digit mask conflicts with the current mask → skip.
                    - Otherwise → update dp[newMask] = max(dp[newMask], dp[mask] + num).
                → Return the maximum dp value.
            4. Return the accumulated result modulo 1e9+7.

            -------------------------------------------------------------------------
        */

        int n = vals.length ;

        List<List<Integer>> tree = new ArrayList<>() ;
        for (int i = 0 ; i < n ; i ++) 
        {
            tree.add(new ArrayList<>()) ;
        }

        int root = -1 ;

        for (int u = 0 ; u < n ; u ++) 
        {
            int v = par[u] ;

            if (v == -1) 
            {
                root = u ;
                continue ;
            }

            tree.get(v).add(u) ;
        }

        int[] res = new int[1] ;

        dfs(root, tree, vals, res) ;

        return res[0] % mod ;
    }

    
    List<Integer> dfs(int root, List<List<Integer>> tree, int[] vals, int[] res) 
    {
        List<Integer> nums = new ArrayList<>() ;

        nums.add(vals[root]) ;

        for (int child : tree.get(root)) 
        {
            nums.addAll(dfs(child, tree, vals, res)) ;
        }

        res[0] = (res[0] + calcMaxScore(nums)) % mod ;

        return nums;
    }

    int calcMaxScore(List<Integer> nums) 
    {
        long[] dp = new long[1 << 10] ;

        for (int num : nums) 
        {
            int mask = digitMask(num) ;

            if (mask == -1) continue ;

            long[] newDp = dp.clone() ;

            for (int used = 0 ; used < (1 << 10) ; used ++) 
            {

                if ((used & mask) == 0) 
                {
                    int newMask = used | mask ;
                    newDp[newMask] = Math.max(newDp[newMask], (dp[used] + num) % mod) ;
                }
            }

            dp = newDp ;
        }

        long max = 0 ;

        for (long v : dp) 
        {
            max = Math.max(max, v % mod) ;
        }

        return (int)(max % mod) ;
    }

    int digitMask(int num) 
    {
        if (num == 0) return 1 << 0 ;

        int mask = 0 ;

        while (num > 0) 
        {
            int d = num % 10 ;
            if ((mask & (1 << d)) != 0) return -1 ; 
            mask |= (1 << d) ;
            num /= 10 ;
        }

        return mask ;
    }
}
