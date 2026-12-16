<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #148 — Sort List

### *Linked Lists · Linked List, Two Pointers, Divide and Conquer, Sorting, Merge Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#148** | 🟡 Medium | Linked List, Two Pointers, Divide and Conquer, Sorting, Merge Sort | [`Solution0148_SortList_Approach1.java`](./Solution0148_SortList_Approach1.java) · [`Solution0148_SortList_Approach2.java`](./Solution0148_SortList_Approach2.java) | [Open Problem](https://leetcode.com/problems/sort-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a linked list, return _the list after sorting it in**ascending order**_.

**Example 1:**

![](./images/lc_0148_sort_list_img1.jpg)
    
    
    **Input:** head = [4,2,1,3]
    **Output:** [1,2,3,4]
    

**Example 2:**

![](./images/lc_0148_sort_list_img2.jpg)
    
    
    **Input:** head = [-1,5,3,4,0]
    **Output:** [-1,0,3,4,5]
    

**Example 3:**
    
    
    **Input:** head = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 5 * 10^4]`.
  * `-10^5 <= Node.val <= 10^5`



**Follow up:** Can you sort the linked list in `O(n logn)` time and `O(1)` memory (i.e. constant space)?

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ 🔥 8 ms Runtime Beats 99.20% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0148_SortList_Approach1.java`](./Solution0148_SortList_Approach1.java)

#### 📝 Explanation

**Problem Intuition and Approach**

We need to **sort a linked list** in ascending order. The challenge is to achieve an **O(n log n)** time complexity and ideally **O(1)** space complexity (no additional memory).

**Why O(n log n)?** know this ?**

- A linked list cannot use random access (as arrays can), so efficient algorithms like **merge sort** or **bottom-up merge sort** are ideal for this problem.

**Approach: Merge Sort for Linked List**

**Why Merge Sort?**

- **O(n log n) time complexity**: Merge sort splits the list into two halves recursively, then merges them.
- **Stable Sorting**: Maintains the relative order of equal elements.
- **Linked List Friendly**: Unlike quicksort, merge sort does not require random access and efficiently handles linked lists.

---

**Algorithm Steps**

1. **Divide**:
   - Use a **slow and fast pointer** approach to find the middle of the linked list.
   - Split the list into two halves.

2. **Conquer**:
   - Recursively sort both halves.

3. **Combine**:
   - Use a **merge function** to combine the sorted halves into one sorted list.

---

**Code Implementations**

**C++ Implementation**

---

**Java Implementation**

---

**Python 3 Implementation**

---

**Complexity Analysis**

- **Time Complexity**:
  -  O(n log n)  because merge sort recursively splits the list into halves and merges them.

- **Space Complexity**:
  - **In-Place Merge (C++ and Java)**:  O(1)  additional space.
  - **Python Recursion**:  O( log n)  due to recursive call stack. In practical terms, Python will have slightly higher memory usage due to recursion overhead.

---

**Key Optimizations**

1. **Efficient Middle Detection**:
   Using slow/fast pointers ensures finding the middle in O(n).

2. **In-Place Merging**:
   By adjusting `next` pointers rather than creating new nodes, we ensure constant space usage.

---

_Explanation source: [original post](https://leetcode.com/problems/sort-list/solutions/6102645/)_

```java
import java.util.*;

public class Solution0148_SortList_Approach1 {
//takesoumen collection 
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;
        
        // Find the middle of the list
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        
        // Split the list
        ListNode mid = slow.next;
        slow.next = null;
        
        ListNode left = sortList(head);
        ListNode right = sortList(mid);
        
        return merge(left, right);
    }
    
    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        
        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0148_SortList_Approach2.java`](./Solution0148_SortList_Approach2.java)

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
public class Solution0148_SortList_Approach2 {
    // Merge Sort Implementation
    public ListNode getMid(ListNode head){
        ListNode slow=head, fast=head.next;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }
    public ListNode merge(ListNode left, ListNode right){
        ListNode dummy = new ListNode();
        ListNode tail = dummy;

        while(left != null && right != null){
            if(left.val < right.val){
                tail.next = left;
                left = left.next;
            }else{
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }
        if(left != null){
            tail.next = left;
        }
        if(right != null){
            tail.next = right;
        }
        return dummy.next;
    }
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }

        // Split the list in 2 halfs
        ListNode left = head;
        ListNode right = getMid(head);
        ListNode tmp = right.next;
        right.next = null;
        right = tmp;

        left = sortList(left);
        right = sortList(right);
        return merge(left, right);
    }
}

// Using a Heap to sort the list
class Solution {
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        ListNode temp = head;
        while(temp.next!=null){
            queue.add(temp.val);
            temp = temp.next;
        }
        queue.add(temp.val);
        temp = head;
        while(!queue.isEmpty()){
            temp.val = queue.poll();
            temp = temp.next;
        }
        return head;  
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0148_SortList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0148_sort_list/java/Solution0148_SortList_Approach1Test.java)
- [`Solution0148_SortList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0148_sort_list/java/Solution0148_SortList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
