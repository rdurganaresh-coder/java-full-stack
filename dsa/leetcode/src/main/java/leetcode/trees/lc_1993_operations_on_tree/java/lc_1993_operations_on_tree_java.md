<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1993 — Operations on Tree

### *Trees & Tries · Array, Hash Table, Tree, Depth-First Search, Breadth-First Search, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1993** | 🟡 Medium | Array, Hash Table, Tree, Depth-First Search, Breadth-First Search, Design | [`Solution1993_OperationsOnTree_Approach1.java`](./Solution1993_OperationsOnTree_Approach1.java) · [`Solution1993_OperationsOnTree_Approach2.java`](./Solution1993_OperationsOnTree_Approach2.java) · [`Solution1993_OperationsOnTree_Approach3.java`](./Solution1993_OperationsOnTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/operations-on-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a tree with `n` nodes numbered from `0` to `n - 1` in the form of a parent array `parent` where `parent[i]` is the parent of the `i^th` node. The root of the tree is node `0`, so `parent[0] = -1` since it has no parent. You want to design a data structure that allows users to lock, unlock, and upgrade nodes in the tree.

The data structure should support the following functions:

  * **Lock:** **Locks** the given node for the given user and prevents other users from locking the same node. You may only lock a node using this function if the node is unlocked.
  * **Unlock: Unlocks** the given node for the given user. You may only unlock a node using this function if it is currently locked by the same user.
  * **Upgrade****: Locks** the given node for the given user and **unlocks** all of its descendants **regardless** of who locked it. You may only upgrade a node if **all** 3 conditions are true: 
    * The node is unlocked,
    * It has at least one locked descendant (by **any** user), and
    * It does not have any locked ancestors.



Implement the `LockingTree` class:

  * `LockingTree(int[] parent)` initializes the data structure with the parent array.
  * `lock(int num, int user)` returns `true` if it is possible for the user with id `user` to lock the node `num`, or `false` otherwise. If it is possible, the node `num` will become**locked** by the user with id `user`.
  * `unlock(int num, int user)` returns `true` if it is possible for the user with id `user` to unlock the node `num`, or `false` otherwise. If it is possible, the node `num` will become **unlocked**.
  * `upgrade(int num, int user)` returns `true` if it is possible for the user with id `user` to upgrade the node `num`, or `false` otherwise. If it is possible, the node `num` will be **upgraded**.



**Example 1:**

![](./images/lc_1993_operations_on_tree_img1.png)
    
    
    **Input**
    ["LockingTree", "lock", "unlock", "unlock", "lock", "upgrade", "lock"]
    [[[-1, 0, 0, 1, 1, 2, 2]], [2, 2], [2, 3], [2, 2], [4, 5], [0, 1], [0, 1]]
    **Output**
    [null, true, false, true, true, true, false]
    
    **Explanation**
    LockingTree lockingTree = new LockingTree([-1, 0, 0, 1, 1, 2, 2]);
    lockingTree.lock(2, 2);    // return true because node 2 is unlocked.
                               // Node 2 will now be locked by user 2.
    lockingTree.unlock(2, 3);  // return false because user 3 cannot unlock a node locked by user 2.
    lockingTree.unlock(2, 2);  // return true because node 2 was previously locked by user 2.
                               // Node 2 will now be unlocked.
    lockingTree.lock(4, 5);    // return true because node 4 is unlocked.
                               // Node 4 will now be locked by user 5.
    lockingTree.upgrade(0, 1); // return true because node 0 is unlocked and has at least one locked descendant (node 4).
                               // Node 0 will now be locked by user 1 and node 4 will now be unlocked.
    lockingTree.lock(0, 1);    // return false because node 0 is already locked.
    

**Constraints:**

  * `n == parent.length`
  * `2 <= n <= 2000`
  * `0 <= parent[i] <= n - 1` for `i != 0`
  * `parent[0] == -1`
  * `0 <= num <= n - 1`
  * `1 <= user <= 10^4`
  * `parent` represents a valid tree.
  * At most `2000` calls **in total** will be made to `lock`, `unlock`, and `upgrade`.

---

## ☕ Java Solutions

### 💡 Approach 1: 1993. Operations on Tree — [`Solution1993_OperationsOnTree_Approach1.java`](./Solution1993_OperationsOnTree_Approach1.java)

#### 📝 Explanation

**1993. Operations on Tree**

**Problem Link**

https://leetcode.com/problems/operations-on-tree/

---

**Problem Statement**

You are given a tree with `n` nodes numbered `0` to `n - 1` in the form of a parent array `parent` where `parent[i]` is the parent of the `i-th` node. The root of the tree is node `0`, so `parent[0] = -1`. Design a data structure that supports locking, unlocking, and upgrading nodes in the tree.

Operations:

- **Lock**: Locks node `num` for `user`. Succeeds only if the node is currently unlocked.
- **Unlock**: Unlocks node `num` for `user`. Succeeds only if the node is currently locked by the same `user`.
- **Upgrade**: Locks node `num` for `user` and unlocks all of its descendants. Succeeds only if: (1) node `num` is unlocked, (2) it has at least one locked descendant (by any user), and (3) none of its ancestors are locked.

Implement the `LockingTree` class:

- `LockingTree(int[] parent)` initializes the data structure.
- `lock(int num, int user)` returns `true` and locks the node if possible, `false` otherwise.
- `unlock(int num, int user)` returns `true` and unlocks the node if possible, `false` otherwise.
- `upgrade(int num, int user)` returns `true` and upgrades the node if possible, `false` otherwise.

---

**Example 1**

Input

Output

Explanation:

- `lock(2, 2)`: node `2` is unlocked; locks it for user `2`. Returns `true`.
- `unlock(2, 3)`: node `2` is locked by user `2`, not user `3`. Returns `false`.
- `unlock(2, 2)`: node `2` is locked by user `2`. Unlocks it. Returns `true`.
- `lock(4, 5)`: node `4` is unlocked; locks it for user `5`. Returns `true`.
- `upgrade(0, 1)`: node `0` is unlocked, has no locked ancestors, and has locked descendant node `4`. Locks node `0` for user `1` and unlocks node `4`. Returns `true`.
- `lock(0, 1)`: node `0` is already locked. Returns `false`.

---

**Constraints**

---

**Approach: Tree Structure with Lock State Tracking and Ancestor/Descendant Validation**

**Goal**

Implement a node-level locking system on a tree that enforces per-user ownership, ancestral non-interference, and subtree-wide state transitions on upgrade.

---

**Core Idea**

Lock state is encoded as a single integer per node in the `locked` array: `0` means unlocked; any non-zero value is the user ID holding the lock. This eliminates a separate boolean array and allows ownership checks in one comparison.

`lock` and `unlock` are trivial O(1) state checks and assignments. The complexity lives in `upgrade`, which must satisfy three conditions simultaneously:

1. **No locked ancestors**: Walk from `num` to the root via `parent` pointers. Any non-zero `locked` value encountered immediately disqualifies the upgrade.
2. **At least one locked descendant**: DFS the subtree rooted at `num`, counting and simultaneously unlocking every locked node found. A count greater than zero satisfies this condition.
3. **Claim the lock on `num`**: After a successful DFS, set `locked[num] = user`.

Conditions 1 and 2 are structurally separate traversals in opposite directions. The DFS both checks and mutates (unlock) in a single pass, so no second traversal is needed to clean up descendants.

An adjacency list of children (`child`) is built during construction from the parent array. This makes DFS O(subtree size) rather than O(n), since child access is direct rather than requiring a scan of the entire parent array.

---

**Data Structures**

**`int[] locked`**: Array of size `n`. `locked[i] == 0` means node `i` is unlocked; `locked[i] == user` means node `i` is locked by that user. Doubles as both a lock state and ownership record.

**`int[] parent`**: Stored parent array enabling O(1) parent access for upward ancestor traversal in `upgrade`.

**`ArrayList<Integer>[] child`**: Adjacency list built from `parent` during construction. `child[i]` holds the list of direct children of node `i`. Enables O(subtree size) downward DFS without scanning the entire tree.

---

**Algorithm Steps**

**Constructor `LockingTree(int[] parent)`**:
1. Store `parent`.
2. Allocate `locked[n]` initialized to all zeros.
3. Allocate `child[n]` as an array of `ArrayList<Integer>`, each initialized to an empty list.
4. For each node `i` from `1` to `n - 1`: add `i` to `child[parent[i]]`.

**`lock(num, user)`**:
1. If `locked[num] != 0`, return `false`.
2. Set `locked[num] = user`, return `true`.

**`unlock(num, user)`**:
1. If `locked[num] != user`, return `false`.
2. Set `locked[num] = 0`, return `true`.

**`upgrade(num, user)`**:
1. Walk from `num` to the root: `node = num`, then `node = parent[node]` until `node == -1`.
   - If `locked[node] != 0` at any step, return `false`.
2. Call `dfs(num)` to count and unlock all locked descendants (including `num` itself, which is currently unlocked so contributes `0` to the count).
   - If the result is `0`, no locked descendants exist; return `false`.
   - If the result is `> 0`, set `locked[num] = user`, return `true`.

**`dfs(node)`**:
1. Initialize `lockedCount = 0`.
2. If `locked[node] != 0`: set `locked[node] = 0`, increment `lockedCount`.
3. For each child in `child[node]`: `lockedCount += dfs(child)`.
4. Return `lockedCount`.

---

**Why It Works**

The ancestor walk and the descendant DFS are fully independent: the ancestor walk moves upward toward the root (bounded by tree depth), while the DFS moves downward into the subtree (bounded by subtree size). Neither traversal interferes with the other.

The DFS unlocks while counting in a single pass. Because `upgrade` is only called when `locked[num] == 0` (verified in step 1 of `upgrade` since the ancestor walk starts at `num` itself), `num` contributes `0` to `lockedCount`, so the count reflects only true descendants. This means the `> 0` check on the DFS result correctly enforces condition 2 without special-casing the root of the upgrade call.

Encoding lock state as a user ID (rather than a boolean plus a separate owner field) makes ownership validation in `unlock` a single comparison: `locked[num] != user` rejects both unlocked nodes and nodes locked by other users in one check, since `0` is not a valid user ID (users are in `[1, 10^4]`).

---

**Time Complexity**

where `depth` is the distance from `num` to the root and `subtree_size` is the number of nodes in the subtree rooted at `num`. In the worst case (root upgrade on a linear chain), both are O(n).

---

**Space Complexity**

The `locked`, `parent`, and `child` arrays each occupy O(n) space. The DFS call stack occupies O(h) additional space where `h` is the tree height, bounded by O(n) in the worst case.

---

**Java Implementation**

_Explanation source: [original post](https://leetcode.com/problems/operations-on-tree/solutions/8418669/)_

```java
import java.util.*;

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
```

### 💡 Approach 2: [Java] Easy solution with BFS — [`Solution1993_OperationsOnTree_Approach2.java`](./Solution1993_OperationsOnTree_Approach2.java)

```java
import java.util.*;

public class Solution1993_OperationsOnTree_Approach2 {
    class LockingTree {
        private final Map<Integer, TreeNode> nodes;
        private final int[] parent, locked;
    
        public LockingTree(final int[] parent) {
            this.nodes = new HashMap<>();
            this.parent = parent;
            this.locked = new int[parent.length];
    
            Arrays.fill(locked, -1);
    
            nodes.put(0, new TreeNode(0));
    
            for(int i = 1; i < parent.length; ++i) {
                nodes.putIfAbsent(parent[i], new TreeNode(parent[i]));
                nodes.putIfAbsent(i, new TreeNode(i));
    
                nodes.get(parent[i]).children.add(nodes.get(i));
            }
        }
        
        public boolean lock(final int num, final int user) {
            if(locked[num] > -1)
                return false;
    
            locked[num] = user;
    
            return true;
        }
        
        public boolean unlock(final int num, final int user) {
            if(locked[num] == -1 || locked[num] != user)
                return false;
    
            locked[num] = -1;
    
            return true;
        }
        
        public boolean upgrade(final int num, final int user) {
            if(!nodes.containsKey(num))
                return false;
    
            int i = num;
    
            while(i > -1) {
                if(locked[i] > -1)
                    return false;
    
                i = parent[i];
            }
    
            final Queue<TreeNode> queue = new LinkedList<>();
    
            queue.offer(nodes.get(num));
    
            boolean upgraded = false;
    
            while(!queue.isEmpty()) {
                final TreeNode curr = queue.poll();
    
                for(final TreeNode child : curr.children) {
                    if(locked[child.num] > -1)
                        upgraded = true;
                    
                    locked[child.num] = -1;
    
                    queue.offer(child);
                }
            }
    
            if(upgraded)
                lock(num, user);
    
            return upgraded;
        }
    
        private final class TreeNode {
            public final int num;
            public List<TreeNode> children;
    
            public TreeNode(final int num) {
                this.num = num;
                this.children = new ArrayList<>();
            }
        }
    }
    
    /**
     * Your LockingTree object will be instantiated and called as such:
     * LockingTree obj = new LockingTree(parent);
     * boolean param_1 = obj.lock(num,user);
     * boolean param_2 = obj.unlock(num,user);
     * boolean param_3 = obj.upgrade(num,user);
     */
}
```

### 💡 Approach 3: DFS WITH TREENODE CREATION [JAVA] — [`Solution1993_OperationsOnTree_Approach3.java`](./Solution1993_OperationsOnTree_Approach3.java)

```java
import java.util.*;

public class Solution1993_OperationsOnTree_Approach3 {
    class Node{
        int nodeName;
        Node parent;
        List<Node> childs;
        boolean isLocked;
        int lockedId;
        int lockedAncestor;
        int lockedDecendant;
        Node(int nodeName,Node parent){
            this.nodeName=nodeName;
            this.parent = parent;
            this.childs=new ArrayList<>();
            this.isLocked = false;
            this.lockedId = -1;
            this.lockedAncestor = 0;
            this.lockedDecendant = 0;
        }
    }
    class LockingTree {
    
        Map<Integer,Node> map;
    
        public LockingTree(int[] parent) {
            map = new HashMap<>();
            for(int i=0;i<parent.length;i++){
                Node newNode = new Node(i,null);
                map.put(i,newNode);
            }
            for(int i=1;i<parent.length;i++){
                Node node = map.get(i);
                node.parent = map.get(parent[i]);
            }
            for(int i=1;i<parent.length;i++){
                Node parentNode = map.get(parent[i]);
                parentNode.childs.add(map.get(i));
            }
        }
        
        public boolean lock(int num, int user) {
            Node currNode = map.get(num);
            if(currNode.isLocked){
                return false;
            }
    
            Node temp = currNode.parent;
            while(temp!=null){
                temp.lockedDecendant++;
                temp=temp.parent;
            }
    
            dfs_inc(currNode.childs,true);
    
            currNode.isLocked = true;
            currNode.lockedId = user;
            return true;
        }
        
        public boolean unlock(int num, int user) {
            Node currNode = map.get(num);
            if(!currNode.isLocked){
                return false;
            }
            if(!Objects.equals(currNode.lockedId,user)){
                return false;
            }
    
            Node temp = currNode.parent;
            while(temp!=null){
                temp.lockedDecendant--;
                temp=temp.parent;
            }
    
            dfs_inc(currNode.childs,false);
    
            currNode.isLocked = false;
            currNode.lockedId = -1;
            return true;
        }
        
        public boolean upgrade(int num, int user) {
            Node currNode = map.get(num);
            if(currNode.isLocked){
                return false;
            }
            if(currNode.lockedAncestor!=0){
                return false;
            }
            if(currNode.lockedDecendant<1){
                return false;
            }
    
            dfs_unlock(currNode.childs);
            lock(currNode.nodeName,user);
            return true;
    
        }
    
        public void dfs_inc(List<Node> lis,boolean isPlus){
            if(lis.size()==0){
                return;
            }
            for(int i=0;i<lis.size();i++){
                Node curr = lis.get(i);
                if(isPlus){
                    curr.lockedAncestor++;
                }else{
                    curr.lockedAncestor--;
                }
                dfs_inc(curr.childs,isPlus);
            }
        }
        public void dfs_unlock(List<Node> lis){
            if(lis.size()==0){
                return;
            }
            for(int i=0;i<lis.size();i++){
                Node curr = lis.get(i);
                if(curr.isLocked){
                    unlock(curr.nodeName,curr.lockedId);
                }
                dfs_unlock(curr.childs);
            }
        }
    }
    
    /**
     * Your LockingTree object will be instantiated and called as such:
     * LockingTree obj = new LockingTree(parent);
     * boolean param_1 = obj.lock(num,user);
     * boolean param_2 = obj.unlock(num,user);
     * boolean param_3 = obj.upgrade(num,user);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1993_OperationsOnTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1993_operations_on_tree/java/Solution1993_OperationsOnTree_Approach1Test.java)
- [`Solution1993_OperationsOnTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1993_operations_on_tree/java/Solution1993_OperationsOnTree_Approach2Test.java)
- [`Solution1993_OperationsOnTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1993_operations_on_tree/java/Solution1993_OperationsOnTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
