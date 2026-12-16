package leetcode.trees.lc_0715_range_module.java;

// Problem: Range Module
// Approach 3/3: || Super Easy Solution ✅|| Dynamic Segment Tree + Lazy Propagation 🔥||
// Source: https://leetcode.com/problems/range-module/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #715 - Range Module (Hard)
 *
 * A Range Module is a module that tracks ranges of numbers. Design a data structure to track the ranges
 * represented as half-open intervals and query about them.
 *
 * A half-open interval [left, right) denotes all the real numbers x where left <= x < right.
 *
 * Implement the RangeModule class:
 *
 * - RangeModule() Initializes the object of the data structure.
 *
 * - void addRange(int left, int right) Adds the half-open interval [left, right), tracking every real
 * number in that interval. Adding an interval that partially overlaps with currently tracked numbers should
 * add any numbers in the interval [left, right) that are not already tracked.
 *
 * - boolean queryRange(int left, int right) Returns true if every real number in the interval [left, right)
 * is currently being tracked, and false otherwise.
 *
 * - void removeRange(int left, int right) Stops tracking every real number currently being tracked in the
 * half-open interval [left, right).
 *
 * Example 1:
 *
 * Input
 * ["RangeModule", "addRange", "removeRange", "queryRange", "queryRange", "queryRange"]
 * [[], [10, 20], [14, 16], [10, 14], [13, 15], [16, 17]]
 * Output
 * [null, null, null, true, false, true]
 *
 * Explanation
 * RangeModule rangeModule = new RangeModule();
 * rangeModule.addRange(10, 20);
 * rangeModule.removeRange(14, 16);
 * rangeModule.queryRange(10, 14); // return True,(Every number in [10, 14) is being tracked)
 * rangeModule.queryRange(13, 15); // return False,(Numbers like 14, 14.03, 14.17 in [13, 15) are not being
 * tracked)
 * rangeModule.queryRange(16, 17); // return True, (The number 16 in [16, 17) is still being tracked,
 * despite the remove operation)
 *
 * Constraints:
 *
 * - 1 <= left < right <= 10^9
 *
 * - At most 10^4 calls will be made to addRange, queryRange, and removeRange.
 */
public class Solution0715_RangeModule_Approach3 {
    class Node{
        int left,right,lazy,result;
        Node leftNode,rightNode;
        boolean containsLazy;
        Node(int result,int left,int right){
            this.result = result;
            this.left = left;
            this.right = right;
        }
    }
    
    class RangeModule {
        Node root;
        public RangeModule() {
            root = new Node(0,1,(int)1e9 - 1);
        }
        
        public void addRange(int left, int right) {
            addQuery(root,left,right - 1);
        }
        private void addQuery(Node node,int left,int right){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(l > right || h < left) return;
            if(l >= left && h <= right){
                node.lazy = 1;
                node.result = 1;
                node.containsLazy = true;
                return;
            }
            push(node);
            addQuery(node.leftNode,left,right);
            addQuery(node.rightNode,left,right);
            node.result = Math.min(node.leftNode.result,node.rightNode.result);
        }
        
        public boolean queryRange(int left, int right){
           boolean cond = getQuery(root,left,right - 1) ;
           return cond;
        }
        private boolean getQuery(Node node,int left,int right){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(l > right || h < left) return true;
            if(l >= left && h <= right){
                return node.result == 1;
            }
            push(node);
            return getQuery(node.leftNode,left,right) && getQuery(node.rightNode,left,right);
        }
        public void removeRange(int left, int right) {
            removeQuery(root,left,right - 1);
        }
        private void removeQuery(Node node,int left,int right){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(l > right || h < left) return;
            if(l >= left && h <= right){
                node.result = 0;
                node.lazy = 0;
                node.containsLazy = true;
                return;
            }
            push(node);
            removeQuery(node.leftNode,left,right);
            removeQuery(node.rightNode,left,right);
            node.result = Math.min(node.leftNode.result,node.rightNode.result);
        }
        private void push(Node node){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(node.leftNode == null){
                node.leftNode = new Node(0,l,mid);
            }
            if(node.rightNode == null){
                node.rightNode = new Node(0,mid + 1,h);
            }
            if(!node.containsLazy)return;
            node.leftNode.result = node.lazy;
            node.rightNode.result = node.lazy;
            node.leftNode.lazy = node.lazy;
            node.rightNode.lazy = node.lazy;
            node.rightNode.containsLazy = true;
            node.leftNode.containsLazy = true;
            node.lazy = 0;
            node.containsLazy = false;
        }
    }
    
    /**
     * Your RangeModule object will be instantiated and called as such:
     * RangeModule obj = new RangeModule();
     * obj.addRange(left,right);
     * boolean param_2 = obj.queryRange(left,right);
     * obj.removeRange(left,right);
     */
}
