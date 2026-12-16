<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #19 — Remove Nth Node From End of List

### *Linked Lists · Linked List, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#19** | 🟡 Medium | Linked List, Two Pointers | [`Solution0019_RemoveNthNodeFromEndOfList_Approach1.java`](./Solution0019_RemoveNthNodeFromEndOfList_Approach1.java) · [`Solution0019_RemoveNthNodeFromEndOfList_Approach2.java`](./Solution0019_RemoveNthNodeFromEndOfList_Approach2.java) · [`Solution0019_RemoveNthNodeFromEndOfList_Approach3.java`](./Solution0019_RemoveNthNodeFromEndOfList_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a linked list, remove the `n^th` node from the end of the list and return its head.

**Example 1:**

![](./images/lc_0019_remove_nth_node_from_end_of_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], n = 2
    **Output:** [1,2,3,5]
    

**Example 2:**
    
    
    **Input:** head = [1], n = 1
    **Output:** []
    

**Example 3:**
    
    
    **Input:** head = [1,2], n = 1
    **Output:** [1]
    

**Constraints:**

  * The number of nodes in the list is `sz`.
  * `1 <= sz <= 30`
  * `0 <= Node.val <= 100`
  * `1 <= n <= sz`



**Follow up:** Could you do this in one pass?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Using distance between two pointers — [`Solution0019_RemoveNthNodeFromEndOfList_Approach1.java`](./Solution0019_RemoveNthNodeFromEndOfList_Approach1.java)

#### 📝 Explanation

**Intuition**

Using distance between two pointers to find nth node from the last.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

A challenging point of this question is that Linked List doesn't have index number, so we don't know which node is the last Nth node from the last.

My strategy is to create `dummy` pointer and create distance `dummy` pointer and `head` pointer.

Now we move `dummy` and `head` at the same time until `head` is at the last node.

This example has `n = 2`, so we should remove ` node 4`. Luckily, we stop at `node 3` which is right before `node 4`. That is very important.

Why?

That's because if we stop right before target node, we can remove the target node like this.

But what if we stop at the target node.

It's going to be tough to remove the target node. That's why it's important to stop right before the target node.

Before we return a new list, we have one more problem. How can we return whole new list? Because `head` pointer is now the last node and `dummy` pointer is pointing to `node 3`.

That's why at first we have `dummy` pointer and `result` pointer. The `result` pointer is still pointing to `node 1`.

All we have to do is just

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialize variables:**
    - We create a dummy node `res` with a value of 0 and set its next pointer to the head of the original list. This dummy node helps in handling edge cases when removing the first node.
    - We initialize another pointer `dummy` to the dummy node `res`. This pointer will be used to traverse the list.

2. **Move `head` pointer forward by `n` nodes:**
    - We iterate `n` times using a for loop to advance the `head` pointer `n` nodes forward. This effectively moves `head` to the nth node from the beginning.

3. **Find the node before the node to be removed:**
    - We use a while loop to traverse the list with both `head` and `dummy` pointers.
    - As long as `head` is not None, we move both `head` and `dummy` pointers one node forward in each iteration.
    - After this loop, `dummy` will be pointing to the node right before the node to be removed.

4. **Remove the nth node from the end:**
    - Once the loop finishes, `dummy` will be pointing to the node right before the node to be removed.
    - We update the `next` pointer of the node pointed by `dummy` to skip the next node, effectively removing the nth node from the end.

5. **Return the modified list:**
    - Finally, we return the next node after the dummy node `res`, which is the head of the modified list.

This algorithm effectively removes the nth node from the end of the linked list by traversing it only once.

---

**⭐️ Subscribe URL**

_Explanation source: [original post](https://leetcode.com/problems/remove-nth-node-from-end-of-list/solutions/6750818/)_

```java
import java.util.*;

public class Solution0019_RemoveNthNodeFromEndOfList_Approach1 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode res = new ListNode(0, head);
        ListNode dummy = res;

        for (int i = 0; i < n; i++) {
            head = head.next;
        }

        while (head != null) {
            head = head.next;
            dummy = dummy.next;
        }

        dummy.next = dummy.next.next;

        return res.next;        
    }
}
```

### 💡 Approach 2: [Beats 100%🔥] | One Pass Solution 🚀 | Java, C++, Python, JavaScript — [`Solution0019_RemoveNthNodeFromEndOfList_Approach2.java`](./Solution0019_RemoveNthNodeFromEndOfList_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

The goal is to remove the  node from the end of a linked list in a single pass.

The strategy used here is the **Two-Pointer (Fast & Slow) approach**. By moving a "fast" pointer (`ptr`)  steps ahead, we create a gap of size  between it and a "slow" pointer (`temp`). When the fast pointer reaches the end of the list, the slow pointer will be sitting exactly one node *before* the node that needs to be deleted.

---

**🚀 Approach**

1. **Initialize Pointers:** Both `ptr` (fast) and `temp` (slow) start at the `head`.
2. **Create the Gap:** Move the `ptr` forward  times.
3. **Advance Together:** Move both `ptr` and `temp` forward one step at a time until `ptr` reaches the last node (`ptr.next == null`).
4. **Edge Case - Removing Head:** If after creating the gap, `ptr` is already `null`, it means we need to remove the first node of the list. We return `head.next`.
5. **Delete Node:** Change the `next` pointer of the `temp` node to skip the target node: `temp.next = temp.next.next`.

**⚙️ Dry Run Analogy**

Imagine two people walking. Person A starts walking and gets a head start of  meters. Then Person B starts walking at the same speed. When Person A hits the wall at the end of the hallway, Person B is exactly  meters away from that wall.

---

**📈 Complexity**

* **Time complexity:** *`O(L)`* — Where  is the length of the linked list. We traverse the list exactly once.
* **Space complexity:** *`O(1)`* — We only use two additional pointers regardless of the list size.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/remove-nth-node-from-end-of-list/solutions/7573886/)_

```java
import java.util.*;

public class Solution0019_RemoveNthNodeFromEndOfList_Approach2 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // Handle single node list
        if (head.next == null) return null;
        
        ListNode ptr = head;
        ListNode temp = head;
        
        // Move ptr forward n times to create the gap
        int i = 1;
        while (i <= n) {
            ptr = ptr.next; 
            i++;
        }
        
        // If ptr becomes null, we need to remove the head
        if (ptr == null) return head.next;
        
        // Move both until ptr reaches the last node
        while (ptr.next != null) {
            ptr = ptr.next;
            temp = temp.next;
        } 
        
        // Skip the nth node from the end
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
        
        return head;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0019_RemoveNthNodeFromEndOfList_Approach3.java`](./Solution0019_RemoveNthNodeFromEndOfList_Approach3.java)

```java
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

//         Using Two Pointer Approach:
//         Take a pointer second and put it at (n+1)th position from the beginning
//         Take pointer first and move it forward till second reaches Last Node and second.next points to null
//         At that point we would have reached the (n-1)th node from the end using the pointer first
//         Unlink or Skip that node

public class Solution0019_RemoveNthNodeFromEndOfList_Approach3 {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null || head.next == null) return null;

        ListNode temp = new ListNode(0);
        temp.next = head;
        ListNode first = temp, second = temp;

        while (n > 0) {
            second = second.next;
            n--;
        }

        while (second.next != null) {
            second = second.next;
            first = first.next;
        }

        first.next = first.next.next;
        return temp.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0019_RemoveNthNodeFromEndOfList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0019_remove_nth_node_from_end_of_list/java/Solution0019_RemoveNthNodeFromEndOfList_Approach1Test.java)
- [`Solution0019_RemoveNthNodeFromEndOfList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0019_remove_nth_node_from_end_of_list/java/Solution0019_RemoveNthNodeFromEndOfList_Approach2Test.java)
- [`Solution0019_RemoveNthNodeFromEndOfList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0019_remove_nth_node_from_end_of_list/java/Solution0019_RemoveNthNodeFromEndOfList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
