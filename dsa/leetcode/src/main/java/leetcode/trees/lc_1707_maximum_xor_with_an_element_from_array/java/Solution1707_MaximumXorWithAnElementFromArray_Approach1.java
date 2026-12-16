package leetcode.trees.lc_1707_maximum_xor_with_an_element_from_array.java;

// Problem: Maximum XOR With an Element From Array
// Approach 1/2: Maximum XOR With Limit Using Trie + Offline Queries | Full Intuition & Java Solution
// Source: https://leetcode.com/problems/maximum-xor-with-an-element-from-array/

import java.util.*;

class Node{
    Node links[]=new Node[2];
    public Node(){

    }
    public boolean containsKey(int ind){
        return (links[ind]!=null);
    }
    public Node get(int ind){
        return links[ind];
    }
    public void put(int ind,Node node){
        links[ind]=node;
    }
}
class Trie{
    public static Node root;
    public Trie(){
        root=new Node();
    }
    public static void insert(int num){
        Node node=root;
        for(int i=31;i>=0;i--){
            int bit=(num>>i)&1;
            if(!node.containsKey(bit)){
                node.put(bit,new Node());
            }
            node=node.get(bit);
        }
    }
    public static int getMax(int num){
        Node node=root;
        int maxNum=0;
        for(int i=31;i>=0;i--){
            int bit=(num>>i)&1;
            if(node.containsKey(1-bit)){
                maxNum=maxNum|(1<<i);
                node=node.get(1-bit);
            }
            else{
                node=node.get(bit);
            }
        }
        return maxNum;
    }
}
/**
 * [PROBLEM STATEMENT]
 * #1707 - Maximum XOR With an Element From Array (Hard)
 *
 * You are given an array nums consisting of non-negative integers. You are also given a queries array,
 * where queries[i] = [x_i, m_i].
 *
 * The answer to the i^th query is the maximum bitwise XOR value of x_i and any element of nums that does
 * not exceed m_i. In other words, the answer is max(nums[j] XOR x_i) for all j such that nums[j] <= m_i. If
 * all elements in nums are larger than m_i, then the answer is -1.
 *
 * Return an integer array answer where answer.length == queries.length and answer[i] is the answer to the
 * i^th query.
 *
 * Example 1:
 *
 * Input: nums = [0,1,2,3,4], queries = [[3,1],[1,3],[5,6]]
 * Output: [3,3,7]
 * Explanation:
 * 1) 0 and 1 are the only two integers not greater than 1. 0 XOR 3 = 3 and 1 XOR 3 = 2. The larger of the
 * two is 3.
 * 2) 1 XOR 2 = 3.
 * 3) 5 XOR 2 = 7.
 *
 * Example 2:
 *
 * Input: nums = [5,2,4,6,6,3], queries = [[12,4],[8,1],[6,3]]
 * Output: [15,-1,5]
 *
 * Constraints:
 *
 * - 1 <= nums.length, queries.length <= 10^5
 *
 * - queries[i].length == 2
 *
 * - 0 <= nums[j], x_i, m_i <= 10^9
 */
public class Solution1707_MaximumXorWithAnElementFromArray_Approach1 {
    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);
        List<Integer> res=new ArrayList<>(Collections.nCopies(queries.length,0));
        List<int[]> offlineQueries=new ArrayList<>();
        int index=0;
        for(int[] arr:queries){
            offlineQueries.add(new int[]{arr[1],arr[0],index++});
        }
        Collections.sort(offlineQueries,Comparator.comparingInt(a->a[0]));
        int i=0;
        int n=nums.length;
        Trie trie=new Trie();
        for(int[] it:offlineQueries){
            while(i<n&&nums[i]<=it[0]){
                trie.insert(nums[i]);
                i++;
            }
            if(i!=0){
                res.set(it[2],trie.getMax(it[1]));
            }
            else{
                res.set(it[2],-1);
            }
        }
        int idx=0;
        int arr1[]=new int[res.size()];
        for(int j=0;j<res.size();j++){
            arr1[idx++]=res.get(j);
        }
        return arr1;
        
    }
}
