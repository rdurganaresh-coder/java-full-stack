<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #449 — Serialize and Deserialize BST

### *Trees & Tries · String, Tree, Depth-First Search, Breadth-First Search, Design, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#449** | 🟡 Medium | String, Tree, Depth-First Search, Breadth-First Search, Design, Binary Search Tree, Binary Tree | [`Solution0449_SerializeAndDeserializeBst.java`](./Solution0449_SerializeAndDeserializeBst.java) | [Open Problem](https://leetcode.com/problems/serialize-and-deserialize-bst/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Serialization is converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.

Design an algorithm to serialize and deserialize a **binary search tree**. There is no restriction on how your serialization/deserialization algorithm should work. You need to ensure that a binary search tree can be serialized to a string, and this string can be deserialized to the original tree structure.

**The encoded string should be as compact as possible.**

**Example 1:**
    
    
    **Input:** root = [2,1,3]
    **Output:** [2,1,3]
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `0 <= Node.val <= 10^4`
  * The input tree is **guaranteed** to be a binary search tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Java || BFS || O(N) — [`Solution0449_SerializeAndDeserializeBst.java`](./Solution0449_SerializeAndDeserializeBst.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
---
            BFS Approach
---

**Approach**

<!-- Describe your approach to solving the problem. -->

**Root -> String       |    Encoding**

- Put the base condition if given null don't need to work just return
- "#" -> value is null

- Now there some value exist in the given root
- Create a queue for level order traversal this queue will have the track of next level if exist

- Since for the first time we need to do Serialize
               root   -> string
               string -> root
- now create string builder since each time we need to update the string

- for the first time add the root to the queue and start the traversing

- since each time we will be adding nodes to the queue so once queue will be empty it means there is not node exist in the tree
- Traverse till queue gets empty

- poll the current node of queue and take is as current node

- now each time traver the loop ckeck if this current node is null so we need to add null to our string so do add # => null as we said earlier and go next node

- now if its not null so add its value to the string builder and add a space to the end and add its left and right to the queue

- add current nodes left and right in the queue for next level traversal

- now return the findings

**Decoding      | String  -> Root(tree)**

- Again the base condition if data given is null return null

- If not the need to traverse the data string
- Create a Queue which will have track of all the level we are adding

- In Encoding we have added " " after adding the currrent node value so now we need to split our string from " " and maek it string array

- Now the first index value will be root since we have dont level order traversal so make it root and add it to the queue

- Take a index from since we have take 0 as root since we need to traverse the string array and run the loop till we have queue it gets null

- poll the queue and the poll elemetn will be parent node for this

-  now if the value at the index in string array isn'n null -> # add it to parent left and add the node to queue for next level building blocks

- Increse the index to 1 - 2 - . . .
`Index++`
- now again if there is not null so add this value to current nodes right side
- add the newly create node to the queue for next level building block

- Incres the index
`Index++`
- Traversing going on till there is next level building block exit in the queue once its gets empty return the root

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/serialize-and-deserialize-bst/solutions/7273003/)_

```java
import java.util.*;

public class Solution0449_SerializeAndDeserializeBst {
    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     *     int val;
     *     TreeNode left;
     *     TreeNode right;
     *     TreeNode(int x) { val = x; }
     * }
     */
    public class Codec {
    
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            if(root==null)return "#";
            //BFS
            Queue<TreeNode>queue=new LinkedList<>();
            StringBuilder str=new StringBuilder();
            queue.add(root);
            while(!queue.isEmpty()){
                TreeNode cnode=queue.poll();
                if(cnode==null){
                    str.append("# ");
                    continue;
                }
                str.append(cnode.val).append(" ");
                queue.add(cnode.left);
                queue.add(cnode.right);
            }
            return str.toString();
        }
    
        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            if(data==null)return null;
            Queue<TreeNode>queue=new LinkedList<>();
            String[]strarray=data.split(" ");
            if(strarray[0].equals("#"))return null;
            TreeNode root=new TreeNode(Integer.parseInt(strarray[0]));
            queue.add(root);
            int index=1;
            while(!queue.isEmpty()){
                TreeNode cnode=queue.poll();
                // "# " meanse next data item is null
                if(!strarray[index].equals("#")){
                    TreeNode left=new TreeNode(Integer.parseInt(strarray[index]));
                    cnode.left=left;
                    queue.add(left);
                }
                index++;
                if(!strarray[index].equals("#")){
                    TreeNode right=new TreeNode(Integer.parseInt(strarray[index]));
                    cnode.right=right;
                    queue.add(right);
                }
                index++;
            }
            return root;
        }
    }
    
    // Your Codec object will be instantiated and called as such:
    // Codec ser = new Codec();
    // Codec deser = new Codec();
    // String tree = ser.serialize(root);
    // TreeNode ans = deser.deserialize(tree);
    // return ans;
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0449_SerializeAndDeserializeBstTest.java`](../../../../../../test/java/leetcode/trees/lc_0449_serialize_and_deserialize_bst/java/Solution0449_SerializeAndDeserializeBstTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
