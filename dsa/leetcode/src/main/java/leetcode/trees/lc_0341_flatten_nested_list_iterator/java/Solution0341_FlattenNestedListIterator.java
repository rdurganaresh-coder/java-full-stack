package leetcode.trees.lc_0341_flatten_nested_list_iterator.java;

// Problem: Flatten Nested List Iterator
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/flatten-nested-list-iterator/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #341 - Flatten Nested List Iterator (Medium)
 *
 * You are given a nested list of integers nestedList. Each element is either an integer or a list whose
 * elements may also be integers or other lists. Implement an iterator to flatten it.
 *
 * Implement the NestedIterator class:
 *
 * - NestedIterator(List<NestedInteger> nestedList) Initializes the iterator with the nested list nestedList.
 *
 * - int next() Returns the next integer in the nested list.
 *
 * - boolean hasNext() Returns true if there are still some integers in the nested list and false otherwise.
 *
 * Your code will be tested with the following pseudocode:
 *
 * initialize iterator with nestedList
 * res = []
 * while iterator.hasNext()
 *     append iterator.next() to the end of res
 * return res
 *
 * If res matches the expected flattened list, then your code will be judged as correct.
 *
 * Example 1:
 *
 * Input: nestedList = [[1,1],2,[1,1]]
 * Output: [1,1,2,1,1]
 * Explanation: By calling next repeatedly until hasNext returns false, the order of elements returned by
 * next should be: [1,1,2,1,1].
 *
 * Example 2:
 *
 * Input: nestedList = [1,[4,[6]]]
 * Output: [1,4,6]
 * Explanation: By calling next repeatedly until hasNext returns false, the order of elements returned by
 * next should be: [1,4,6].
 *
 * Constraints:
 *
 * - 1 <= nestedList.length <= 500
 *
 * - The values of the integers in the nested list is in the range [-10^6, 10^6].
 */
public class Solution0341_FlattenNestedListIterator {
    public class NestedIterator implements Iterator<Integer> {
        Queue<NestedInteger> q; // here we use Queue in place of revesed stack
    
        public NestedIterator(List<NestedInteger> nestedList) {
            q = new LinkedList<>();
            dfs(nestedList);
        }
    
        @Override
        public Integer next() {
            return q.poll().getInteger();
        }
    
        @Override
        public boolean hasNext() {
            return !q.isEmpty();
        }
    
        private void dfs(List<NestedInteger> nestedList){
            for(NestedInteger n : nestedList){
                if(n.isInteger())
                    q.add(n);
                else
                    dfs(n.getList());    
            }
        }
    }
}
