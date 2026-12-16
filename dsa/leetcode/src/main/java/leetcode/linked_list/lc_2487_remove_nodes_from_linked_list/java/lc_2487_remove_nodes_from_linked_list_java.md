<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2487 — Remove Nodes From Linked List

### *Linked Lists · Linked List, Stack, Recursion, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2487** | 🟡 Medium | Linked List, Stack, Recursion, Monotonic Stack | [`Solution2487_RemoveNodesFromLinkedList_Approach1.java`](./Solution2487_RemoveNodesFromLinkedList_Approach1.java) · [`Solution2487_RemoveNodesFromLinkedList_Approach2.java`](./Solution2487_RemoveNodesFromLinkedList_Approach2.java) · [`Solution2487_RemoveNodesFromLinkedList_Approach3.java`](./Solution2487_RemoveNodesFromLinkedList_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-nodes-from-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a linked list.

Remove every node which has a node with a greater value anywhere to the right side of it.

Return _the_`head` _of the modified linked list._

**Example 1:**

![](./images/lc_2487_remove_nodes_from_linked_list_img1.png)
    
    
    **Input:** head = [5,2,13,3,8]
    **Output:** [13,8]
    **Explanation:** The nodes that should be removed are 5, 2 and 3.
    - Node 13 is to the right of node 5.
    - Node 13 is to the right of node 2.
    - Node 8 is to the right of node 3.
    

**Example 2:**
    
    
    **Input:** head = [1,1,1,1]
    **Output:** [1,1,1,1]
    **Explanation:** Every node has value 1, so no nodes are removed.
    

**Constraints:**

  * The number of the nodes in the given list is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2487_RemoveNodesFromLinkedList_Approach1.java`](./Solution2487_RemoveNodesFromLinkedList_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

[Submission Link](https://leetcode.com/problems/remove-nodes-from-linked-list/submissions/1250452066)

**\uD83C\uDFAF Problem Explanation**

We are given a linked list and the task is to remove every node which has a node with a greater value anywhere to its right.

---

**Method 1: Monotonic Stack Approach**

**\uD83E\uDD14 Intuition**

One approach is to traverse the linked list and maintain a stack to store nodes in non-decreasing order of their values. While traversing, if we encounter a node with a value greater than the top element of the stack, we pop elements from the stack until the condition is met. This ensures that the stack contains only nodes with the highest values seen so far. Finally, we reverse the stack to get the modified linked list.

**\uD83E\uDDE0 Approach**

1. Initialize a stack to store nodes in non-increasing order of their values.
2. Traverse the linked list:
    - If the current node\'s value is greater than the top element of the stack, pop elements from the stack until the condition is met.
    - Push the current node onto the stack.
3. Reverse the stack to obtain the modified linked list.
4. Return the head of the modified linked list.

**\u2699\uFE0F Dry Run**

**Given Linked List:** 5 -> 2 -> 13 -> 3 -> 8**

Iteration | Node | Stack
:------:|:------:|:-------------:
Step 1  |   5   |   5
Step 2  |   2   |  5, 2
Step 3  |   13  |  ~~5, 2,~~ 13
Step 4  |   3   |  13, 3
Step 5  |   8   |  13, ~~3,~~ 8

**Stack: [13, 8]**
Now Creating Linked List using stack from top-bottom from tail to head.
**Result: 13 -> 8**

**\uD83D\uDCD2 Complexity**

- \u23F0 Time complexity: $$O(n)$$, where n is the number of nodes in the linked list.
    - Outer while: O(n)
    - Inner while: O(n - k), where k is length of resultand linked list
    - Stack while: O(k)
    - Total Time complexity: O(n) + O(n-k) + O(k) = O(2n) -> O(n). This is a linear 2 pass solution.
    **Note:** Even thought there is nested while loop TC is O(n) because a node is pushed and popped from the stack at most once.
- \uD83E\uDDFA Space complexity: $$O(n)$$, to store nodes in the stack.

**\uD83E\uDDD1\u200D\uD83D\uDCBB Code**

---

**Method 2: Recursive Approach**

**\uD83E\uDD14 Intuition**

We can use recursion to traverse the linked list and at each step, we compare the current node\'s value with the value of the next greater node. If the next greater node has a value less than the current node, we keep the current node; otherwise, we skip the current node.

**\uD83E\uDDE0 Approach**

1. Recursively traverse the linked list.
2. At each step, compare the current node\'s value with the value of the next greater node.
3. If the next greater node has a value less than the current node, keep the current node; otherwise, skip the current node.
4. Return the head of the modified linked list.

**\uD83D\uDCD2 Complexity**

- \u23F0 Time complexity: O(n), where n is the number of nodes in the linked list.
- \uD83E\uDDFA Space complexity: O(n), due to the recursive stack space.

**\uD83E\uDDD1\u200D\uD83D\uDCBB Code**

---

**Method 3: Reverse and Filter Approach (Best)**

**\uD83E\uDD14 Intuition**

We can reverse the given linked list first. Then we traverse the reversed list, keeping nodes whose values are greater than or equal to the previous node\'s value. After traversing, we reverse the resulting list to obtain the modified linked list.

**\uD83E\uDDE0 Approach**

1. Reverse the given linked list.
2. Initialize a dummy node to hold the result.
3. Traverse the reversed list, keeping nodes whose values are greater than or equal to the previous node\'s value.
4. Reverse the resulting list to obtain the modified linked list.
5. Return the head of the modified linked list.

**\u2699\uFE0F Dry Run**

 Process | Linked List
:----:|:----:
Given Linked List |    5 -> 2 -> 13 -> 3 -> 8
Reverse it   |      8-> 3 -> 13 -> 2 -> 5
Remove Nodes smaller than Previous nodes | 8 -> 13
Reverse it again | 13 -> 8

**\uD83D\uDCD2 Complexity**

- \u23F0 Time complexity: $$O(n)$$, where n is the number of nodes in the linked list. 3 pass.
- \uD83E\uDDFA Space complexity: $$O(1)$$, as no extra space is used apart from a few pointers.

**\uD83E\uDDD1\u200D\uD83D\uDCBB Code**

---

**\uD83D\uDD28 Futher Optimising Code - Filter and Reversal at same time**

**\uD83E\uDD14 Intuition**

Instead of filting and reversing serpately we can do both at once.

**\uD83D\uDCD2 Complexity**

- \u23F0 Time complexity: $$O(n)$$, 2 pass
- \uD83E\uDDFA Space complexity: $$O(1)$$

**\uD83E\uDDD1\u200D\uD83D\uDCBB Code**

**\u2699\uFE0F Dry Run**

**Given Linked List: 5 -> 2 -> 13 -> 3 -> 8**

**First Reverse it: 8-> 3 -> 13 -> 2 -> 5**
**Filter and reverse:**
prev | curr | Linked List | Resultant Linked List
:---:|:---:|:---:|:---:|
8   |   3    | 8 **x** 3 -> 13 -> 2 -> 5 | 8 -> null
8   |   13   | 8 <- 13 **x** 2 -> 5 | 13 -> 8 -> null
13  |   2    | 13 -> 8 **x** 2 -> 5 | 13 -> 8 -> null
13  |   5    | 13 -> 8 **x** 5 | 13 -> 8 -> null

Each node and its\'s pointers
5 -> null | 2 -> 5 | 13 -> 8 | 3 -> 13 | 8 -> null
:---:|:---:|:---:|:---:|:---:

**Result: 13 -> 8**

---
**Please consider giving an Upvote!**

_Explanation source: [original post](https://leetcode.com/problems/remove-nodes-from-linked-list/solutions/5118366/)_

```java
import java.util.*;

public class Solution2487_RemoveNodesFromLinkedList_Approach1 {
    public ListNode removeNodes(ListNode head) {
        Stack<ListNode> stack = new Stack<>();
        ListNode current = head;

        // Add nodes to the stack
        while (current != null) {
            stack.push(current);
            current = current.next;
        }

        current = stack.pop();
        int maximum = current.val;
        ListNode resultList = new ListNode(maximum);

        // Remove nodes from the stack and add to result
        while (!stack.isEmpty()) {
            current = stack.pop();
            // Current should not be added to the result
            if (current.val < maximum) {
                continue;
            }
            // Add new node with current's value to front of the result
            else {
                ListNode newNode = new ListNode(current.val);
                newNode.next = resultList;
                resultList = newNode;
                maximum = current.val;
            }
        }

        return resultList;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2487_RemoveNodesFromLinkedList_Approach2.java`](./Solution2487_RemoveNodesFromLinkedList_Approach2.java)

```java
import java.util.*;

public class Solution2487_RemoveNodesFromLinkedList_Approach2 {   
    public ListNode removeNodes(ListNode head) {
        // Base case, reached end of the list
        if (head == null || head.next == null) {
            return head;
        }

        // Recursive call
        ListNode nextNode = removeNodes(head.next);

        // If the next node has greater value than head, delete the head
        // Return next node, which removes the current head and makes next the new head
        if (head.val < nextNode.val) {
            return nextNode;
        }

        // Keep the head
        head.next = nextNode;
        return head;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2487_RemoveNodesFromLinkedList_Approach3.java`](./Solution2487_RemoveNodesFromLinkedList_Approach3.java)

```java
import java.util.*;

public class Solution2487_RemoveNodesFromLinkedList_Approach3 {
    private ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        ListNode nextTemp = null;

        // Set each node's next pointer to the previous node
        while (current != null) {
            nextTemp = current.next;
            current.next = prev;
            prev = current;
            current = nextTemp;
        }
        
        return prev;
    }

    public ListNode removeNodes(ListNode head) {
        // Reverse the original linked list
        head = reverseList(head);

        int maximum = 0;
        ListNode prev = null;
        ListNode current = head;

        // Traverse the list deleting nodes
        while (current != null) {
            maximum = Math.max(maximum, current.val);

            // Delete nodes that are smaller than maximum
            if (current.val < maximum) {
                // Delete current by skipping
                prev.next = current.next;
                ListNode deleted = current;
                current = current.next;
                deleted.next = null;
            }

            // Current does not need to be deleted
            else {
                prev = current;
                current = current.next;
            }
        }
        
        // Reverse and return the modified linked list
        return reverseList(head);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2487_RemoveNodesFromLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2487_remove_nodes_from_linked_list/java/Solution2487_RemoveNodesFromLinkedList_Approach1Test.java)
- [`Solution2487_RemoveNodesFromLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2487_remove_nodes_from_linked_list/java/Solution2487_RemoveNodesFromLinkedList_Approach2Test.java)
- [`Solution2487_RemoveNodesFromLinkedList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2487_remove_nodes_from_linked_list/java/Solution2487_RemoveNodesFromLinkedList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
