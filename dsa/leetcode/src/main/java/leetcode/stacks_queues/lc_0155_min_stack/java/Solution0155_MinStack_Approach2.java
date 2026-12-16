package leetcode.stacks_queues.lc_0155_min_stack.java;

// Problem: Min Stack
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/min-stack/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #155 - Min Stack (Medium)
 *
 * Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.
 *
 * Implement the MinStack class:
 *
 * - MinStack() initializes the stack object.
 *
 * - void push(int value) pushes the element value onto the stack.
 *
 * - void pop() removes the element on the top of the stack.
 *
 * - int top() gets the top element of the stack.
 *
 * - int getMin() retrieves the minimum element in the stack.
 *
 * You must implement a solution with O(1) time complexity for each function.
 *
 * Example 1:
 *
 * Input
 * ["MinStack","push","push","push","getMin","pop","top","getMin"]
 * [[],[-2],[0],[-3],[],[],[],[]]
 *
 * Output
 * [null,null,null,null,-3,null,0,-2]
 *
 * Explanation
 * MinStack minStack = new MinStack();
 * minStack.push(-2);
 * minStack.push(0);
 * minStack.push(-3);
 * minStack.getMin(); // return -3
 * minStack.pop();
 * minStack.top();    // return 0
 * minStack.getMin(); // return -2
 *
 * Constraints:
 *
 * - -2^31 <= val <= 2^31 - 1
 *
 * - Methods pop, top and getMin operations will always be called on non-empty stacks.
 *
 * - At most 3 * 10^4 calls will be made to push, pop, top, and getMin.
 */
public class Solution0155_MinStack_Approach2 {
    class MinStack {
    
        private Stack<Integer> stack;
        private Stack<Integer> minStack;
    
        public MinStack() {
            stack = new Stack<>();
            minStack = new Stack<>();
        }
    
        public void push(int val) {
            stack.push(val);
    
            // The min stack may be empty, so we need to check it
            val = Math.min(val, minStack.isEmpty() ? val : minStack.peek());
            minStack.push(val);
        }
    
        public void pop() {
            stack.pop();
            minStack.pop();
        }
    
        public int top() {
            return stack.peek();
        }
    
        public int getMin() {
            return minStack.peek();
        }
    }
    /**
     * Your MinStack object will be instantiated and called as such:
     * MinStack obj = new MinStack();
     * obj.push(val);
     * obj.pop();
     * int param_3 = obj.top();
     * int param_4 = obj.getMin();
     */
}
