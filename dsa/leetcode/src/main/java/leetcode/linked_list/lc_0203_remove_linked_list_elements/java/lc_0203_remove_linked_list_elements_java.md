<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #203 — Remove Linked List Elements

### *Linked Lists · Linked List, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#203** | 🟢 Easy | Linked List, Recursion | [`Solution0203_RemoveLinkedListElements_Approach1.java`](./Solution0203_RemoveLinkedListElements_Approach1.java) · [`Solution0203_RemoveLinkedListElements_Approach2.java`](./Solution0203_RemoveLinkedListElements_Approach2.java) | [Open Problem](https://leetcode.com/problems/remove-linked-list-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a linked list and an integer `val`, remove all the nodes of the linked list that has `Node.val == val`, and return _the new head_.

**Example 1:**

![](./images/lc_0203_remove_linked_list_elements_img1.jpg)
    
    
    **Input:** head = [1,2,6,3,4,5,6], val = 6
    **Output:** [1,2,3,4,5]
    

**Example 2:**
    
    
    **Input:** head = [], val = 1
    **Output:** []
    

**Example 3:**
    
    
    **Input:** head = [7,7,7,7], val = 7
    **Output:** []
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 10^4]`.
  * `1 <= Node.val <= 50`
  * `0 <= val <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Dummy Pointer — [`Solution0203_RemoveLinkedListElements_Approach1.java`](./Solution0203_RemoveLinkedListElements_Approach1.java)

#### 📝 Explanation

**Intuition**

Using dummy node

---

**Solution Video Link**

**[⭐️ 203. Remove Linked List Elements video is available from here](https://youtu.be/Ra0XHDTM-ts)**

Thank you for your support!

---

**Intuition**

Create an answer node and copy it as dummy node to return entire new linked list and delete the first node if it is target value.

**Approach**

1. Create a new node 'ans' with value 0 and set its next pointer to the 'head' of the input linked list. This is done to simplify the handling of the edge case where the head node of the linked list needs to be removed.

2. Create a new node 'dummy' and set it to 'ans'. This 'dummy' node will be used to traverse the linked list and remove nodes with the value 'val'.

3. Start a while loop that continues until 'dummy' is not None. This loop iterates through the linked list.

4. Inside the outer while loop, start another while loop that continues as long as 'dummy.next' is not None and the value of 'dummy.next' is equal to 'val'. This inner loop skips all the consecutive nodes with the value 'val'.

5. Inside the inner while loop, update the 'next' pointer of 'dummy' to skip the node with the value 'val' by setting it to 'dummy.next.next'. This effectively removes the node with the value 'val' from the linked list.

6. After the inner while loop, move 'dummy' one step forward by setting it to 'dummy.next'. This is done to continue traversing the linked list.

7. Repeat steps 4-6 until the inner while loop can no longer find consecutive nodes with the value 'val'. At this point, 'dummy' will be pointing to the last node in the original linked list, or None if all nodes with the value 'val' have been removed.

8. Return the 'next' pointer of 'ans', which is the head of the modified linked list with nodes containing the value 'val' removed.

**Complexity**

- Time complexity: O(N)
N is the number of nodes in the linked list. This is because the code iterates through the linked list once with a single while loop. The inner while loop only runs when the value of the next node matches the given value 'val', and in the worst case, it may iterate through all the nodes in the linked list.

- Space complexity: O(1)
The code uses a constant amount of extra space. The only extra space used is for the two pointers 'ans' and 'dummy', which are used to manipulate the linked list, and they do not depend on the size of the input linked list. The original linked list is modified in place, and no additional data structures are used, resulting in constant space complexity.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ 206 Reverse Linked List video is available from here](https://youtu.be/9TsQmdRAxT8)**

_Explanation source: [original post](https://leetcode.com/problems/remove-linked-list-elements/solutions/6750348/)_

```java
import java.util.*;

public class Solution0203_RemoveLinkedListElements_Approach1 {
    public ListNode removeElements(ListNode head, int val) {
        ListNode ans = new ListNode(0, head);
        ListNode dummy = ans;

        while (dummy != null) {
            while (dummy.next != null && dummy.next.val == val) {
                dummy.next = dummy.next.next;
            }
            dummy = dummy.next;
        }

        return ans.next;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0203_RemoveLinkedListElements_Approach2.java`](./Solution0203_RemoveLinkedListElements_Approach2.java)

```java
import java.util.*;

public class Solution0203_RemoveLinkedListElements_Approach2 {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy, curr = head;
        while(curr != null) {
            ListNode nxt = curr.next;
            
            if(curr.val == val)
                prev.next = nxt;
            else
                prev = curr;
            
            curr = nxt;
        }
        return dummy.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0203_RemoveLinkedListElements_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0203_remove_linked_list_elements/java/Solution0203_RemoveLinkedListElements_Approach1Test.java)
- [`Solution0203_RemoveLinkedListElements_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0203_remove_linked_list_elements/java/Solution0203_RemoveLinkedListElements_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
