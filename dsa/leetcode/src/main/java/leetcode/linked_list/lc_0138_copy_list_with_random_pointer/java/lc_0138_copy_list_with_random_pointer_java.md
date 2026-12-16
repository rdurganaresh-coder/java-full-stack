<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #138 — Copy List with Random Pointer

### *Linked Lists · Hash Table, Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#138** | 🟡 Medium | Hash Table, Linked List | [`Solution0138_CopyListWithRandomPointer_Approach1.java`](./Solution0138_CopyListWithRandomPointer_Approach1.java) · [`Solution0138_CopyListWithRandomPointer_Approach2.java`](./Solution0138_CopyListWithRandomPointer_Approach2.java) | [Open Problem](https://leetcode.com/problems/copy-list-with-random-pointer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A linked list of length `n` is given such that each node contains an additional random pointer, which could point to any node in the list, or `null`.

Construct a [**deep copy**](https://en.wikipedia.org/wiki/Object_copying#Deep_copy) of the list. The deep copy should consist of exactly `n` **brand new** nodes, where each new node has its value set to the value of its corresponding original node. Both the `next` and `random` pointer of the new nodes should point to new nodes in the copied list such that the pointers in the original list and copied list represent the same list state. **None of the pointers in the new list should point to nodes in the original list**.

For example, if there are two nodes `X` and `Y` in the original list, where `X.random --> Y`, then for the corresponding two nodes `x` and `y` in the copied list, `x.random --> y`.

Return _the head of the copied linked list_.

The linked list is represented in the input/output as a list of `n` nodes. Each node is represented as a pair of `[val, random_index]` where:

  * `val`: an integer representing `Node.val`
  * `random_index`: the index of the node (range from `0` to `n-1`) that the `random` pointer points to, or `null` if it does not point to any node.



Your code will **only** be given the `head` of the original linked list.

**Example 1:**

![](./images/lc_0138_copy_list_with_random_pointer_img1.png)
    
    
    **Input:** head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
    **Output:** [[7,null],[13,0],[11,4],[10,2],[1,0]]
    

**Example 2:**

![](./images/lc_0138_copy_list_with_random_pointer_img2.png)
    
    
    **Input:** head = [[1,1],[2,1]]
    **Output:** [[1,1],[2,1]]
    

**Example 3:**

**![](./images/lc_0138_copy_list_with_random_pointer_img3.png)**
    
    
    **Input:** head = [[3,null],[3,0],[3,null]]
    **Output:** [[3,null],[3,0],[3,null]]
    

**Constraints:**

  * `0 <= n <= 1000`
  * `-10^4 <= Node.val <= 10^4`
  * `Node.random` is `null` or is pointing to some node in the linked list.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Solution with HashMap - Python, JavaScript, Java, C++ — [`Solution0138_CopyListWithRandomPointer_Approach1.java`](./Solution0138_CopyListWithRandomPointer_Approach1.java)

#### 📝 Explanation

**Intuition**

The main idea to solve the question of copying a linked list with random pointers is to create a deep copy of the original linked list while maintaining the relationships between nodes. By following these steps below, you can create an exact deep copy of the original linked list, including its random pointers, and return the head of the copied list. This approach ensures that you maintain the relationships between nodes while copying the linked list with minimal time and space complexity.

---

**Solution Video**

**Please subscribe to my channel from here. I have 255 videos as of September 5th, 2023.**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

---

**Approach**

This is based on Python. Other might be different a bit.

1. Create a dictionary (`hash`) to map original nodes to their corresponding copied nodes.
   - Initialize the dictionary with a mapping of `None` to `None`.

2. Traverse the original linked list using a pointer `cur`.
   - While `cur` is not `None`:
     - Create a new node with the same value as the current node and store it in the dictionary `hash` with the current node as the key.
     - Move `cur` to the next node in the original list.

3. Reset the `cur` pointer to the head of the original linked list.

4. Traverse the original linked list again using `cur`.
   - While `cur` is not `None`:
     - Retrieve the copied node from the `hash` dictionary using `cur` as the key and store it in the `copy` variable.
     - Set the `next` pointer of the `copy` node to the copied node obtained from the `hash` dictionary using `cur.next` as the key.
     - Set the `random` pointer of the `copy` node to the copied node obtained from the `hash` dictionary using `cur.random` as the key.
     - Move `cur` to the next node in the original list.

5. Return the copied head node obtained from the `hash` dictionary using the original head node as the key.

This algorithm first creates a mapping of original nodes to their copied nodes and then iterates through the original list twice to connect the `next` and `random` pointers of the copied nodes. Finally, it returns the head of the copied linked list.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/copy-list-with-random-pointer/solutions/6280241/)_

```java
import java.util.*;

public class Solution0138_CopyListWithRandomPointer_Approach1 {
    public Node copyRandomList(Node head) {
        Map<Node, Node> hashMap = new HashMap<>();
        Node cur = head;

        while (cur != null) {
            hashMap.put(cur, new Node(cur.val));
            cur = cur.next;
        }

        cur = head;

        while (cur != null) {
            Node copy = hashMap.get(cur);
            copy.next = hashMap.get(cur.next);
            copy.random = hashMap.get(cur.random);
            cur = cur.next;
        }

        return hashMap.get(head);        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0138_CopyListWithRandomPointer_Approach2.java`](./Solution0138_CopyListWithRandomPointer_Approach2.java)

```java
import java.util.*;

public class Solution0138_CopyListWithRandomPointer_Approach2 {

    public Node copyRandomList(Node head) {
        Node cur = head;
        HashMap<Node, Node> map = new HashMap<>();
        while (cur != null) {
            map.put(cur, new Node(cur.val));
            cur = cur.next;
        }
        cur = head;
        while (cur != null) {
            map.get(cur).next = map.get(cur.next);
            map.get(cur).random = map.get(cur.random);
            cur = cur.next;
        }
        return map.get(head);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0138_CopyListWithRandomPointer_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0138_copy_list_with_random_pointer/java/Solution0138_CopyListWithRandomPointer_Approach1Test.java)
- [`Solution0138_CopyListWithRandomPointer_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0138_copy_list_with_random_pointer/java/Solution0138_CopyListWithRandomPointer_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
