package leetcode.trees.lc_2569_handling_sum_queries_after_update.java;

// Problem: Handling Sum Queries After Update
// Approach 1/2: || Super Easy Solution✅ || Segment Tree + Lazy Propagation 🔥||
// Source: https://leetcode.com/problems/handling-sum-queries-after-update/

import java.util.*;

class Node{
    int left,right,result,lazy;
    Node leftNode,rightNode;
    Node(int result,int left,int right){
        this.result = result;
        this.left = left;
        this.right = right;
    }
    Node(){}
}
/**
 * [PROBLEM STATEMENT]
 * #2569 - Handling Sum Queries After Update (Hard)
 *
 * You are given two 0-indexed arrays nums1 and nums2 and a 2D array queries of queries. There are three
 * types of queries:
 *
 * - For a query of type 1, queries[i] = [1, l, r]. Flip the values from 0 to 1 and from 1 to 0 in nums1
 * from index l to index r. Both l and r are 0-indexed.
 *
 * - For a query of type 2, queries[i] = [2, p, 0]. For every index 0 <= i < n, set nums2[i] = nums2[i] +
 * nums1[i] * p.
 *
 * - For a query of type 3, queries[i] = [3, 0, 0]. Find the sum of the elements in nums2.
 *
 * Return an array containing all the answers to the third type queries.
 *
 * Example 1:
 *
 * Input: nums1 = [1,0,1], nums2 = [0,0,0], queries = [[1,1,1],[2,1,0],[3,0,0]]
 * Output: [3]
 * Explanation: After the first query nums1 becomes [1,1,1]. After the second query, nums2 becomes [1,1,1],
 * so the answer to the third query is 3. Thus, [3] is returned.
 *
 * Example 2:
 *
 * Input: nums1 = [1], nums2 = [5], queries = [[2,0,0],[3,0,0]]
 * Output: [5]
 * Explanation: After the first query, nums2 remains [5], so the answer to the second query is 5. Thus, [5]
 * is returned.
 *
 * Constraints:
 *
 * - 1 <= nums1.length,nums2.length <= 10^5
 *
 * - nums1.length = nums2.length
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[i].length = 3
 *
 * - 0 <= l <= r <= nums1.length - 1
 *
 * - 0 <= p <= 10^6
 *
 * - 0 <= nums1[i] <= 1
 *
 * - 0 <= nums2[i] <= 10^9
 */
public class Solution2569_HandlingSumQueriesAfterUpdate_Approach1 {
    public long[] handleQuery(int[] nums1, int[] nums2, int[][] queries){
        long totalSum = 0;
        Node root = null;
        long res[] = new long[queries.length];
        int index = 0;
        root = constructTree(nums1,0,nums1.length - 1);
        for(int ele : nums2){
            totalSum += ele;
        }
        for(int[] querie : queries){
            switch(querie[0]){
                case 1: updateTree(root,querie[1],querie[2]);
                        break;
                case 2: totalSum = totalSum + (root.result * 1L) * querie[1];
                        break;
                case 3: res[index++] = totalSum;
            }
        }
        return Arrays.copyOf(res,index);
    }
    private void updateTree(Node node,int left,int right){
        int l = node.left,h = node.right;
        int mid = (l - h) / 2 + l;
        if(l > right || h < left) return;
        if(l >= left && h <= right){
            node.result = h - l + 1 - node.result;
            node.lazy ^= 1 ;
            return;
        }
        push(node);
        updateTree(node.leftNode,left,right);
        updateTree(node.rightNode,left,right);
        node.result = node.leftNode.result + node.rightNode.result;
    }
    private Node constructTree(int[]nums,int left,int right){
        Node node = new Node(nums[left],left,right);
        if(left == right){ 
            return node;
        } 
        int mid = (right - left) / 2 + left;
        node.leftNode = constructTree(nums,left,mid);
        node.rightNode = constructTree(nums,mid + 1,right);
        node.result = node.leftNode.result + node.rightNode.result;
        return node;
    }
    private void push(Node node){
        if(node.lazy == 0) return;
        int left = node.left,right = node.right;
        int mid = (right - left) / 2 + left;
        node.leftNode.result = mid - left + 1 -node.leftNode.result;
        node.rightNode.result = right - mid - node.rightNode.result;
        node.leftNode.lazy ^= 1;
        node.rightNode.lazy ^= 1;
        node.lazy = 0;
    }
}
