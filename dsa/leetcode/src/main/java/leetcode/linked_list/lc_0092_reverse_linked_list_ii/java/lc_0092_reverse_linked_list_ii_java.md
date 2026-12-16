<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #92 — Reverse Linked List II

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#92** | 🟡 Medium | Linked List | [`Solution0092_ReverseLinkedListIi_Approach1.java`](./Solution0092_ReverseLinkedListIi_Approach1.java) · [`Solution0092_ReverseLinkedListIi_Approach2.java`](./Solution0092_ReverseLinkedListIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/reverse-linked-list-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a singly linked list and two integers `left` and `right` where `left <= right`, reverse the nodes of the list from position `left` to position `right`, and return _the reversed list_.

**Example 1:**

![](./images/lc_0092_reverse_linked_list_ii_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], left = 2, right = 4
    **Output:** [1,4,3,2,5]
    

**Example 2:**
    
    
    **Input:** head = [5], left = 1, right = 1
    **Output:** [5]
    

**Constraints:**

  * The number of nodes in the list is `n`.
  * `1 <= n <= 500`
  * `-500 <= Node.val <= 500`
  * `1 <= left <= right <= n`



**Follow up:** Could you do it in one pass?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple Solution — [`Solution0092_ReverseLinkedListIi_Approach1.java`](./Solution0092_ReverseLinkedListIi_Approach1.java)

#### 📝 Explanation

If you didn't solve this question, I suggest that you should solve this question first. This is a related question of Reverse Linked List Ⅱ but much easier.

**[⭐️ Reverse Linked List video is available from here](https://youtu.be/9TsQmdRAxT8)**

---

**Solution Video**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

**[⭐️ Reverse Linked List Ⅱ video is available from here](https://youtu.be/vE__gU1MUnw)**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This is based on Python. Other might be different a bit.

1. Check for base cases.
   - If the linked list is empty (`not head`) or `left` is equal to `right`, return the original `head` as there is no reversal needed.

2. Initialize a `dummy` node to simplify edge cases and connect it to the head of the linked list.
   - Create a `dummy` node with a value of 0 and set its `next` pointer to the `head` of the linked list. This dummy node helps in handling the case when `left` is 1.

3. Traverse the list to find the (left-1)-th node.
   - Initialize a `prev` pointer to `dummy`.
   - Loop `left - 1` times to move the `prev` pointer to the node just before the left-th node.

4. Reverse the portion of the linked list from the left-th node to the right-th node.
   - Initialize a `cur` pointer to `prev.next`.
   - Loop `right - left` times to reverse the direction of the pointers in this portion of the linked list:
     - Store the next node (`temp`) of `cur` to avoid losing the reference.
     - Update the `cur.next` to point to `temp.next`, effectively reversing the direction.
     - Move `temp.next` to point to `prev.next`, effectively moving `temp` to the correct position in the reversed portion.
     - Update `prev.next` to point to `temp`, making `temp` the new next node of `prev`.

5. Return the new head of the modified linked list.
   - `dummy.next` points to the head of the modified linked list, so return `dummy.next` as the result.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/reverse-linked-list-ii/solutions/5418381/)_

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
public class Solution0092_ReverseLinkedListIi_Approach1 {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        for (int i = 0; i < left - 1; i++) {
            prev = prev.next;
        }

        ListNode cur = prev.next;

        for (int i = 0; i < right - left; i++) {
            ListNode temp = cur.next;
            cur.next = temp.next;
            temp.next = prev.next;
            prev.next = temp;
        }

        return dummy.next;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0092_ReverseLinkedListIi_Approach2.java`](./Solution0092_ReverseLinkedListIi_Approach2.java)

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
public class Solution0092_ReverseLinkedListIi_Approach2 {
  public ListNode reverseBetween(ListNode head, int left, int right) {

    if (head == null || head.next == null) {
      return head;
    }

    if (left > right || left == right) {
      return head;
    }

    ListNode l = head;
    ListNode prevL = null;
    ListNode r = head;
    ListNode nextR = null;
    int posL = 1;
    int posR = 1;

    while (posL != left) {
      prevL = l;
      l = l.next;
      posL++;
    }

    while (posR != right) {
      r = r.next;
      posR++;
    }

    nextR = r.next;
    r.next = null;
    ListNode node = reverseList(l);
    node.next = nextR;
    if (prevL == null) {
      head = r;
    } else {
      prevL.next = r;
    }
    return head;
  }

  public ListNode reverseList(ListNode l) {
    if (l.next == null) {
      return l;
    }
    ListNode newNode = reverseList(l.next);
    newNode.next = l;
    l.next = null;
    return l;
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0092_ReverseLinkedListIi_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0092_reverse_linked_list_ii/java/Solution0092_ReverseLinkedListIi_Approach1Test.java)
- [`Solution0092_ReverseLinkedListIi_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0092_reverse_linked_list_ii/java/Solution0092_ReverseLinkedListIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
