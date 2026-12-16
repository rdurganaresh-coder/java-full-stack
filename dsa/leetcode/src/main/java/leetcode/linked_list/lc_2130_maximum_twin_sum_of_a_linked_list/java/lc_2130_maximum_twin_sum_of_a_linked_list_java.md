<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2130 — Maximum Twin Sum of a Linked List

### *Linked Lists · Linked List, Two Pointers, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2130** | 🟡 Medium | Linked List, Two Pointers, Stack | [`Solution2130_MaximumTwinSumOfALinkedList_Approach1.java`](./Solution2130_MaximumTwinSumOfALinkedList_Approach1.java) · [`Solution2130_MaximumTwinSumOfALinkedList_Approach2.java`](./Solution2130_MaximumTwinSumOfALinkedList_Approach2.java) · [`Solution2130_MaximumTwinSumOfALinkedList_Approach3.java`](./Solution2130_MaximumTwinSumOfALinkedList_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a linked list of size `n`, where `n` is **even** , the `i^th` node (**0-indexed**) of the linked list is known as the **twin** of the `(n-1-i)^th` node, if `0 <= i <= (n / 2) - 1`.

  * For example, if `n = 4`, then node `0` is the twin of node `3`, and node `1` is the twin of node `2`. These are the only nodes with twins for `n = 4`.



The **twin sum** is defined as the sum of a node and its twin.

Given the `head` of a linked list with even length, return _the**maximum twin sum** of the linked list_.

**Example 1:**

![](./images/lc_2130_maximum_twin_sum_of_a_linked_list_img1.png)
    
    
    **Input:** head = [5,4,2,1]
    **Output:** 6
    **Explanation:**
    Nodes 0 and 1 are the twins of nodes 3 and 2, respectively. All have twin sum = 6.
    There are no other nodes with twins in the linked list.
    Thus, the maximum twin sum of the linked list is 6. 
    

**Example 2:**

![](./images/lc_2130_maximum_twin_sum_of_a_linked_list_img2.png)
    
    
    **Input:** head = [4,2,2,3]
    **Output:** 7
    **Explanation:**
    The nodes with twins present in this linked list are:
    - Node 0 is the twin of node 3 having a twin sum of 4 + 3 = 7.
    - Node 1 is the twin of node 2 having a twin sum of 2 + 2 = 4.
    Thus, the maximum twin sum of the linked list is max(7, 4) = 7. 
    

**Example 3:**

![](./images/lc_2130_maximum_twin_sum_of_a_linked_list_img3.png)
    
    
    **Input:** head = [1,100000]
    **Output:** 100001
    **Explanation:**
    There is only one node with a twin in the linked list having twin sum of 1 + 100000 = 100001.
    

**Constraints:**

  * The number of nodes in the list is an **even** integer in the range `[2, 10^5]`.
  * `1 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Floyd's Tortoise & Hare | Reverse In-place || Stack || DFS  — [`Solution2130_MaximumTwinSumOfALinkedList_Approach1.java`](./Solution2130_MaximumTwinSumOfALinkedList_Approach1.java)

#### 📝 Explanation

---

**Intuition**

The $twin$ of a node in the $\textbf{first half}$ of the linked list is the corresponding node in the $\textbf{second half}$ when viewed from opposite ends.

<div align = center>

</div>

To optimally compute the $maximum~twin~sum$, we need to access nodes from both halves simultaneously.

However, we cannot directly access a node and its twin from the opposite end:

- Thus, we first need a way to split the list into two halves and align corresponding twin nodes for comparison.

---
**Finding the Middle of a linked list**

>Leetcode 876. Middle of the Linked List

A standard technique for finding the midpoint of a linked list is $Floyd's~Tortoise~and~Hare$ algorithm:

- Where a $slow$ pointer advances one node at a time while a $fast$ pointer advances $two~nodes$ at a time.
- When the $fast$ pointer reaches the end, the $slow$ pointer will be at the $middle$ of the list.
<div align=center>

</div>

---

**Reversing the First Half**

>206. Reverse Linked List

Simultaneously, we reverse the first half of the linked list while locating the middle:

- $slow$ pointer traverses the first half.
- Before advancing $slow$, we $reverse$ its pointer.
- By the time $slow$ reaches the middle, the first half has been completely reversed.

<div align=center>

</div>

At the end:

- $prev$ pointing to the $head$ of the reversed first half.
- $slow$ pointing to the $start$ of the second half.

Now, corresponding twin nodes can be compared by traversing both halves together.

---

**Compute Twin Sums**

Since both pointers move in the same direction, every twin pair can be processed simultaenously.

- $prev$ iterates through the reversed first half.
- $slow$ iterates through the second half.

<div align=center>

</div>

For each pair, compute $prev$ node $+$ $slow$ node values and update the $global~max$ twin sum.

Finally, $return$ the maximum value.

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

---

**Stack**

Similar to the previous approach,  but instead of an $in-place~reversal$, we use a $Stack$ to store the values of the first half while locating the midpoint.

Once the middle is reached, the $slow$ pointer continues through the second half while values are popped from the stack.

The stack's $\textbf{FIFO}$ property ensures the nodes from the first half are retrieved in $reverse~order$ to align the $twin$ pair.

---
**Recursion**

Instead of reversing the list, we can leverage $recursion$ to traverse the linked list from both ends simultaneously.

The recursive calls move $right$ to the end of the list, and during the unwinding phase, $right$ effectively traverses from right to left.

Meanwhile, a global $left$ pointer advances from left to right.

This allows us to process each twin pair exactly once and update the maximum twin sum.

**Time Complexity:** $O(n)$
**Space Complexity:** $O(n)$

---

<div align=center>

</div>

_Explanation source: [original post](https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/solutions/8332012/)_

```java
import java.util.*;

public class Solution2130_MaximumTwinSumOfALinkedList_Approach1 {
    public int pairSum(ListNode head) {
        Stack<Integer> half = new Stack<>();
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            half.push(slow.val);
            slow = slow.next;
            fast = fast.next.next;
        }

        int res = 0;
        while (slow != null) {
            res = Math.max(res, half.pop() + slow.val);
            slow = slow.next;
        }

        return res;
    }
}
```

### 💡 Approach 2: Simplest way to solve Maximum Twin Sum of a Linked List — [`Solution2130_MaximumTwinSumOfALinkedList_Approach2.java`](./Solution2130_MaximumTwinSumOfALinkedList_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A twin sum pairs a node from the start of the list with a node from the end. To find the maximum twin sum, we need a way to match each node in the first half with its mirror node in the second half. The simplest way to do this is to reverse the first half of the list while we look for the middle. Then the reversed first half lines up with the second half, and we can read both halves in one pass.

**Approach**

<!-- Describe your approach to solving the problem. -->
We use two pointers. One pointer moves two steps at a time to find the middle. The other pointer moves one step at a time. As we move, we reverse the first half of the list by taking each node and placing it at the front of a new list.

When the fast pointer reaches the end, the first half is fully reversed. The slow pointer now marks the start of the second half.

Next, we walk through both halves together. At each step, we add the values from the current nodes in each half and track the largest sum.

When we reach the end of the list, we return the largest sum.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/solutions/6282824/)_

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
public class Solution2130_MaximumTwinSumOfALinkedList_Approach2 {
    public int pairSum(ListNode head) {
        int ans = 0;
        ListNode newList = null;
        ListNode current = head;
        ListNode currHalf = head;
        
        while (currHalf != null && currHalf.next != null) {
            currHalf = currHalf.next.next;
            ListNode temp = current.next;
            current.next = newList;
            newList = current;
            current = temp;
        }

        while (current != null) {
            ans = Math.max(ans, current.val + newList.val);
            current = current.next;
            newList = newList.next;
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Beats 100% 🔥|| Smart Solution😎|| Notes++ || Java, C++, Python — [`Solution2130_MaximumTwinSumOfALinkedList_Approach3.java`](./Solution2130_MaximumTwinSumOfALinkedList_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

**NOTES**

_Explanation source: [original post](https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/solutions/6527808/)_

```java
import java.util.*;

public class Solution2130_MaximumTwinSumOfALinkedList_Approach3 {
    public int pairSum(ListNode head) {
        ArrayList<Integer> ll = new ArrayList<>();
        ListNode temp = head;
        while(temp!=null){
            ll.add(temp.val);
            temp = temp.next;
        }
        int n = ll.size(),maxx=-1;
        for(int i=0;i<n/2;i++){
            int x = ll.get(i)+ll.get(n-i-1);
            maxx = Math.max(maxx,x);
        }
        return maxx;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2130_MaximumTwinSumOfALinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2130_maximum_twin_sum_of_a_linked_list/java/Solution2130_MaximumTwinSumOfALinkedList_Approach1Test.java)
- [`Solution2130_MaximumTwinSumOfALinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2130_maximum_twin_sum_of_a_linked_list/java/Solution2130_MaximumTwinSumOfALinkedList_Approach2Test.java)
- [`Solution2130_MaximumTwinSumOfALinkedList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2130_maximum_twin_sum_of_a_linked_list/java/Solution2130_MaximumTwinSumOfALinkedList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
