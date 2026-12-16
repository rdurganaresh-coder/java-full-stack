package leetcode.trees.lc_1993_operations_on_tree.java;

// Problem: Operations on Tree
// Approach 1/3: 1993. Operations on Tree
// Source: https://leetcode.com/problems/operations-on-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1993 - Operations on Tree (Medium)
 *
 * You are given a tree with n nodes numbered from 0 to n - 1 in the form of a parent array parent where
 * parent[i] is the parent of the i^th node. The root of the tree is node 0, so parent[0] = -1 since it has
 * no parent. You want to design a data structure that allows users to lock, unlock, and upgrade nodes in
 * the tree.
 *
 * The data structure should support the following functions:
 *
 * - Lock: Locks the given node for the given user and prevents other users from locking the same node. You
 * may only lock a node using this function if the node is unlocked.
 *
 * - Unlock: Unlocks the given node for the given user. You may only unlock a node using this function if it
 * is currently locked by the same user.
 *
 * - Upgrade: Locks the given node for the given user and unlocks all of its descendants regardless of who
 * locked it. You may only upgrade a node if all 3 conditions are true:
 *
 * - The node is unlocked,
 *
 * - It has at least one locked descendant (by any user), and
 *
 * - It does not have any locked ancestors.
 *
 * Implement the LockingTree class:
 *
 * - LockingTree(int[] parent) initializes the data structure with the parent array.
 *
 * - lock(int num, int user) returns true if it is possible for the user with id user to lock the node num,
 * or false otherwise. If it is possible, the node num will become locked by the user with id user.
 *
 * - unlock(int num, int user) returns true if it is possible for the user with id user to unlock the node
 * num, or false otherwise. If it is possible, the node num will become unlocked.
 *
 * - upgrade(int num, int user) returns true if it is possible for the user with id user to upgrade the node
 * num, or false otherwise. If it is possible, the node num will be upgraded.
 *
 * Example 1:
 *
 * Input
 * ["LockingTree", "lock", "unlock", "unlock", "lock", "upgrade", "lock"]
 * [[[-1, 0, 0, 1, 1, 2, 2]], [2, 2], [2, 3], [2, 2], [4, 5], [0, 1], [0, 1]]
 * Output
 * [null, true, false, true, true, true, false]
 *
 * Explanation
 * LockingTree lockingTree = new LockingTree([-1, 0, 0, 1, 1, 2, 2]);
 * lockingTree.lock(2, 2);    // return true because node 2 is unlocked.
 *                            // Node 2 will now be locked by user 2.
 * lockingTree.unlock(2, 3);  // return false because user 3 cannot unlock a node locked by user 2.
 * lockingTree.unlock(2, 2);  // return true because node 2 was previously locked by user 2.
 *                            // Node 2 will now be unlocked.
 * lockingTree.lock(4, 5);    // return true because node 4 is unlocked.
 *                            // Node 4 will now be locked by user 5.
 * lockingTree.upgrade(0, 1); // return true because node 0 is unlocked and has at least one locked
 * descendant (node 4).
 *                            // Node 0 will now be locked by user 1 and node 4 will now be unlocked.
 * lockingTree.lock(0, 1);    // return false because node 0 is already locked.
 *
 * Constraints:
 *
 * - n == parent.length
 *
 * - 2 <= n <= 2000
 *
 * - 0 <= parent[i] <= n - 1 for i != 0
 *
 * - parent[0] == -1
 *
 * - 0 <= num <= n - 1
 *
 * - 1 <= user <= 10^4
 *
 * - parent represents a valid tree.
 *
 * - At most 2000 calls in total will be made to lock, unlock, and upgrade.
 */
public class Solution1993_OperationsOnTree_Approach1 {
    package Trees.Medium;
    
    import java.util.ArrayList;
    
    // LockingTree Class
    class LockingTree {
      // Initialize the lock array
      private int[] locked;
    
      // Initialize the parent array
      private int[] parent;
    
      // Initialize the child array
      private ArrayList<Integer>[] child;
    
      public LockingTree(int[] parent) {
        // Initialize the parent array
        this.parent = parent;
    
        // Initialize the size variable
        int size = this.parent.length;
    
        // Initialize the lock array
        this.locked = new int[size];
    
        // Initialize the child array
        this.child = new ArrayList[size];
    
        // Initialize each child list
        for (int i = 0; i < size; i++) {
          this.child[i] = new ArrayList<>();
        }
    
        // Build the child adjacency list from the parent array
        for (int i = 1; i < size; i++) {
          child[this.parent[i]].add(i);
        }
      }
    
      public boolean lock(int num, int user) {
        // If it is already locked then return false
        if (this.locked[num] != 0) {
          return false;
        }
    
        // Set the lock to user
        this.locked[num] = user;
    
        // Return true
        return true;
      }
    
      public boolean unlock(int num, int user) {
        // If not locked by this user then return false
        if (this.locked[num] != user) {
          return false;
        }
    
        // Set the lock to 0 (unlocked)
        this.locked[num] = 0;
    
        // Return true
        return true;
      }
    
      public boolean upgrade(int num, int user) {
        // Initialize the node value
        int node = num;
    
        // Walk to the root checking for any locked ancestor
        while (node != -1) {
          // If locked[node] is not zero then return false (ancestor is locked)
          if (this.locked[node] != 0) {
            return false;
          }
    
          // Update the node to its parent
          node = this.parent[node];
        }
    
        // DFS the subtree: unlock all locked descendants and count them
        if (this.dfs(num) > 0) {
          // Set the node to locked by user
          this.locked[num] = user;
    
          // Return true
          return true;
        }
    
        // No locked descendants found; upgrade fails
        return false;
      }
    
      // Helper method to unlock all locked descendants and return the count
      private int dfs(int node) {
        // Initialize the lockedCount
        int lockedCount = 0;
    
        // If locked[node] is not zero then unlock it and increment the lockedCount
        if (this.locked[node] != 0) {
          this.locked[node] = 0;
          lockedCount++;
        }
    
        // Recurse into all children
        for (int child : this.child[node]) {
          lockedCount += this.dfs(child);
        }
    
        // Return the lockedCount
        return lockedCount;
      }
    }
    
    /**
     * Your LockingTree object will be instantiated and called as such:
     * LockingTree obj = new LockingTree(parent);
     * boolean param_1 = obj.lock(num,user);
     * boolean param_2 = obj.unlock(num,user);
     * boolean param_3 = obj.upgrade(num,user);
     */
    
    // Main Class
    public class _1993_Operations_on_Tree {
      // Main method to test LockingTree
      public static void main(String[] args) {
        String[] operations = { "LockingTree", "lock", "unlock", "unlock", "lock", "upgrade", "lock" };
    
        ArrayList<int[]> values = new ArrayList<>();
    
        values.add(new int[] { -1, 0, 0, 1, 1, 2, 2 });
        values.add(new int[] { 2, 2 });
        values.add(new int[] { 2, 3 });
        values.add(new int[] { 2, 2 });
        values.add(new int[] { 4, 5 });
        values.add(new int[] { 0, 1 });
        values.add(new int[] { 0, 1 });
    
        // Create the LockingTree object
        LockingTree lockingTree = new LockingTree(values.get(0));
    
        // Loop through the operations and values arrays
        for (int i = 0; i < operations.length; i++) {
          String operation = operations[i];
    
          switch (operation) {
            case "LockingTree" -> {
              lockingTree = new LockingTree(values.get(i));
              System.out.println("null");
            }
            case "lock" -> {
              System.out.println(lockingTree.lock(values.get(i)[0], values.get(i)[1]));
            }
            case "unlock" -> {
              System.out.println(lockingTree.unlock(values.get(i)[0], values.get(i)[1]));
            }
            case "upgrade" -> {
              System.out.println(lockingTree.upgrade(values.get(i)[0], values.get(i)[1]));
            }
          }
        }
      }
    }
}
