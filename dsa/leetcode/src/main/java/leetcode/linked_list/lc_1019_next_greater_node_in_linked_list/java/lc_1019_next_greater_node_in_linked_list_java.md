<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1019 — Next Greater Node In Linked List

### *Linked Lists · Array, Linked List, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1019** | 🟡 Medium | Array, Linked List, Stack, Monotonic Stack | [`Solution1019_NextGreaterNodeInLinkedList_Approach1.java`](./Solution1019_NextGreaterNodeInLinkedList_Approach1.java) · [`Solution1019_NextGreaterNodeInLinkedList_Approach2.java`](./Solution1019_NextGreaterNodeInLinkedList_Approach2.java) · [`Solution1019_NextGreaterNodeInLinkedList_Approach3.java`](./Solution1019_NextGreaterNodeInLinkedList_Approach3.java) | [Open Problem](https://leetcode.com/problems/next-greater-node-in-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a linked list with `n` nodes.

For each node in the list, find the value of the **next greater node**. That is, for each node, find the value of the first node that is next to it and has a **strictly larger** value than it.

Return an integer array `answer` where `answer[i]` is the value of the next greater node of the `i^th` node (**1-indexed**). If the `i^th` node does not have a next greater node, set `answer[i] = 0`.

**Example 1:**

![](./images/lc_1019_next_greater_node_in_linked_list_img1.jpg)
    
    
    **Input:** head = [2,1,5]
    **Output:** [5,5,0]
    

**Example 2:**

![](./images/lc_1019_next_greater_node_in_linked_list_img2.jpg)
    
    
    **Input:** head = [2,7,4,3,5]
    **Output:** [7,0,5,5,0]
    

**Constraints:**

  * The number of nodes in the list is `n`.
  * `1 <= n <= 10^4`
  * `1 <= Node.val <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1019_NextGreaterNodeInLinkedList_Approach1.java`](./Solution1019_NextGreaterNodeInLinkedList_Approach1.java)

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

public class Solution1019_NextGreaterNodeInLinkedList_Approach1 {
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> values = new ArrayList<>();
        while (head != null) {
            values.add(head.val);
            head = head.next;
        }
        
        int n = values.size();
        int[] answer = new int[n];
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < n; ++i) {
            while (!stack.isEmpty() && values.get(stack.peek()) < values.get(i)) {
                answer[stack.peek()] = values.get(i);
                stack.pop();
            }
            stack.add(i);
        }
        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1019_NextGreaterNodeInLinkedList_Approach2.java`](./Solution1019_NextGreaterNodeInLinkedList_Approach2.java)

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

public class Solution1019_NextGreaterNodeInLinkedList_Approach2 {
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> answer = new ArrayList<>();
        Stack<int[]> stack = new Stack<>();
        // We use an integer 'cnt' to represent the index.
        int cnt = 0;

        while (head != null) {
            // Set the next greater value of the current value 'head.val' as 0 by default.
            answer.add(0);
            while (!stack.isEmpty() && head.val > stack.peek()[1]) {
                int[] curr = stack.peek();
                int id = curr[0], val = curr[1];
                stack.pop();
                answer.set(id, head.val);
            }
             // Add both the index and the value to stack.
            stack.add(new int[]{cnt++, head.val});
            head = head.next;
        }
    
        return answer.stream().mapToInt(i -> i).toArray();
    }
}
```

### 💡 Approach 3: 85% Beats || Easy & Simple JAVA Solution — [`Solution1019_NextGreaterNodeInLinkedList_Approach3.java`](./Solution1019_NextGreaterNodeInLinkedList_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/next-greater-node-in-linked-list/solutions/7545099/)_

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
public class Solution1019_NextGreaterNodeInLinkedList_Approach3 {
    public int[] nextLargerNodes(ListNode head) {
        int arr[] = new int[size(head)];
        ListNode temp = head;
        int i=0;
        while(temp!=null){
            arr[i++]=temp.val;
            temp=temp.next;
        }

        int ans[] = new int[arr.length];
        Stack<Integer>st = new Stack<>();
        for( i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()]<arr[i]){
                ans[st.pop()]=arr[i];
            }
            st.push(i);
        }
        return ans;
    }

    public int size(ListNode head){
        ListNode temp = head;
        int s=0;
        while(temp!=null){
            s++;
            temp=temp.next;
        }
        return s;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1019_NextGreaterNodeInLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1019_next_greater_node_in_linked_list/java/Solution1019_NextGreaterNodeInLinkedList_Approach1Test.java)
- [`Solution1019_NextGreaterNodeInLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1019_next_greater_node_in_linked_list/java/Solution1019_NextGreaterNodeInLinkedList_Approach2Test.java)
- [`Solution1019_NextGreaterNodeInLinkedList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1019_next_greater_node_in_linked_list/java/Solution1019_NextGreaterNodeInLinkedList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
