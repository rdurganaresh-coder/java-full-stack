package leetcode.linked_list.lc_1206_design_skiplist.java;

// Problem: Design Skiplist
// Approach 2/3: Java | easy to understand
// Source: https://leetcode.com/problems/design-skiplist/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1206 - Design Skiplist (Hard)
 *
 * Design a Skiplist without using any built-in libraries.
 *
 * A skiplist is a data structure that takes O(log(n)) time to add, erase and search. Comparing with treap
 * and red-black tree which has the same function and performance, the code length of Skiplist can be
 * comparatively short and the idea behind Skiplists is just simple linked lists.
 *
 * For example, we have a Skiplist containing [30,40,50,60,70,90] and we want to add 80 and 45 into it. The
 * Skiplist works this way:
 *
 * Artyom Kalinin [CC BY-SA 3.0], via Wikimedia Commons
 *
 * You can see there are many layers in the Skiplist. Each layer is a sorted linked list. With the help of
 * the top layers, add, erase and search can be faster than O(n). It can be proven that the average time
 * complexity for each operation is O(log(n)) and space complexity is O(n).
 *
 * See more about Skiplist: https://en.wikipedia.org/wiki/Skip_list
 *
 * Implement the Skiplist class:
 *
 * - Skiplist() Initializes the object of the skiplist.
 *
 * - bool search(int target) Returns true if the integer target exists in the Skiplist or false otherwise.
 *
 * - void add(int num) Inserts the value num into the SkipList.
 *
 * - bool erase(int num) Removes the value num from the Skiplist and returns true. If num does not exist in
 * the Skiplist, do nothing and return false. If there exist multiple num values, removing any one of them
 * is fine.
 *
 * Note that duplicates may exist in the Skiplist, your code needs to handle this situation.
 *
 * Example 1:
 *
 * Input
 * ["Skiplist", "add", "add", "add", "search", "add", "search", "erase", "erase", "search"]
 * [[], [1], [2], [3], [0], [4], [1], [0], [1], [1]]
 * Output
 * [null, null, null, null, false, null, true, false, true, false]
 *
 * Explanation
 * Skiplist skiplist = new Skiplist();
 * skiplist.add(1);
 * skiplist.add(2);
 * skiplist.add(3);
 * skiplist.search(0); // return False
 * skiplist.add(4);
 * skiplist.search(1); // return True
 * skiplist.erase(0);  // return False, 0 is not in skiplist.
 * skiplist.erase(1);  // return True
 * skiplist.search(1); // return False, 1 has already been erased.
 *
 * Constraints:
 *
 * - 0 <= num, target <= 2 * 10^4
 *
 * - At most 5 * 10^4 calls will be made to search, add, and erase.
 */
public class Solution1206_DesignSkiplist_Approach2 {
    class Skiplist {
        class Node {
            int val;
            Node next, down;
            public Node(int val, Node next, Node down) {
                this.val = val;
                this.next = next;
                this.down = down;
            }
        }
    
        private Node head = new Node(-1, null, null);
        private Random rand = new Random();
    
        public Skiplist() {}
    
        public boolean search(int target) {
            Node curr = head;
            while (curr != null) {
                // Move right as long as the next value is smaller than target
                while (curr.next != null && curr.next.val < target) {
                    curr = curr.next;
                }
                if (curr.next != null && curr.next.val == target) return true;
                // Move down to the next level
                curr = curr.down;
            }
            return false;
        }
    
        public void add(int num) {
            Deque<Node> stack = new ArrayDeque<>();
            Node curr = head;
            
            // 1. Find the insertion points at every level
            while (curr != null) {
                while (curr.next != null && curr.next.val < num) {
                    curr = curr.next;
                }
                stack.push(curr);
                curr = curr.down;
            }
    
            // 2. Insert at the bottom level and potentially promote upwards
            boolean insertUp = true;
            Node downNode = null;
            while (insertUp && !stack.isEmpty()) {
                Node prev = stack.pop();
                prev.next = new Node(num, prev.next, downNode);
                downNode = prev.next;
                // 50% chance to go up one level
                insertUp = rand.nextBoolean();
            }
    
            // 3. If we promoted all the way up, create a new top level
            if (insertUp) {
                head = new Node(-1, null, head);
            }
        }
    
        public boolean erase(int num) {
            Node curr = head;
            boolean found = false;
            while (curr != null) {
                while (curr.next != null && curr.next.val < num) {
                    curr = curr.next;
                }
                if (curr.next != null && curr.next.val == num) {
                    found = true;
                    curr.next = curr.next.next; // Delete the node at this level
                }
                curr = curr.down; // Move down to delete from lower levels
            }
            return found;
        }
    }
}
