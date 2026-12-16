<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #234 — Palindrome Linked List

### *Linked Lists · Linked List, Two Pointers, Stack, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#234** | 🟢 Easy | Linked List, Two Pointers, Stack, Recursion | [`Solution0234_PalindromeLinkedList_Approach1.java`](./Solution0234_PalindromeLinkedList_Approach1.java) · [`Solution0234_PalindromeLinkedList_Approach2.java`](./Solution0234_PalindromeLinkedList_Approach2.java) · [`Solution0234_PalindromeLinkedList_Approach3.java`](./Solution0234_PalindromeLinkedList_Approach3.java) | [Open Problem](https://leetcode.com/problems/palindrome-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a singly linked list, return `true` _if it is a_ _palindrome_ _or_`false` _otherwise_.

**Example 1:**

![](./images/lc_0234_palindrome_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,2,1]
    **Output:** true
    

**Example 2:**

![](./images/lc_0234_palindrome_linked_list_img2.jpg)
    
    
    **Input:** head = [1,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 10^5]`.
  * `0 <= Node.val <= 9`



**Follow up:** Could you do it in `O(n)` time and `O(1)` space?

---

## ☕ Java Solutions

### 💡 Approach 1: 💡 Interview Approach - 4 Approach : List, Stack, Recursion, Two Pointer Approach — [`Solution0234_PalindromeLinkedList_Approach1.java`](./Solution0234_PalindromeLinkedList_Approach1.java)

#### 📝 Explanation

---

**[Reverse Linked List ( Yesterday's Solution )](https://leetcode.com/problems/reverse-linked-list/solutions/4904297/animated-solution-3-approach-recursion-two-pointer/)**

**Approach ( Using List )**

<!-- Describe your approach to solving the problem. -->
To Check if the Given Linked List is palindrome or not , we can copy the data in list and then check if the list if palindrome or not.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Approach#2 ( Using Stack )**

First push all data in stack, and then traverse linked list and keep popping element from stack one by one, so stack will give you element from last.

**Approach#3 ( Using Recursion )**

As you know, if any problem you can do using stack only then you can use recursion as well ( mostly ).

So we will have one global pointer as curr we will move this pointer once we reach the end and recursion will start from end of the list.

**Approach#4**

The main idea to check palindrome is , if the first and last elements are same or not and then check for second and second last.

So I am thinking what if I create new linked list which would be reversed of the original linked list.

And then I can compare each element one by one.

**But do I need the whole linked list to reverse and compare ?**

No, I just need the second half of linked list to be reversed.

Now the question is how can I get the second half ?
There are two approach
1. Count all nodes first and then move to n/2th node, this would be middle node.
2. Use two pointer one will move with the speed of 1 and one with the speed of 2, so when the fast pointer reaches the end, slow pointer would be at mid.

After getting middle node, reverse the list after that node.
and then compare each element.

_Explanation source: [original post](https://leetcode.com/problems/palindrome-linked-list/solutions/4908031/)_

```java
import java.util.*;

public class Solution0234_PalindromeLinkedList_Approach1 {
    public boolean isPalindrome(ListNode head) {
        List<Integer> list = new ArrayList();
        while(head != null) {
            list.add(head.val);
            head = head.next;
        }
        
        int left = 0;
        int right = list.size()-1;
        while(left < right && list.get(left) == list.get(right)) {
            left++;
            right--;
        }
        return left >= right;
    }
}
```

### 💡 Approach 2: 【Video】Two Pointers — [`Solution0234_PalindromeLinkedList_Approach2.java`](./Solution0234_PalindromeLinkedList_Approach2.java)

#### 📝 Explanation

**Intuition**

Using two pointers

---

**Solution Video video**

**[⭐️ Palindrome Linked List video is available from here](https://youtu.be/X6VjvRSC0-E)**

**You can understand my solution with visualization and I have more +450 videos including System Design for technical interviews**

Thank you for your support!

---

**Approach**

It's good idea to have multiple solutions for your interviews, so let me explain two ways to sovle this question.

**Solution 1**

It's hard to use two pointers for singly linked list. This is my intuition.

---

**⭐️ Intuitive Thinking**

💡 Step-by-step idea:

Since a singly linked list can only be traversed in one direction, we can't easily access elements from both ends.
→ So the idea is to first copy all the values into an array, where we can access any element by index.

With an array, checking for a palindrome becomes straightforward.
→ Just use two pointers—one starting at the beginning and one at the end—and move them toward the center while comparing the values.

Just convert the linked list into array and use two pointers. This is straightforward!

---

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Solution 2**

To achieve follow up question, we don't use array like solution 1.

---

**⭐️ Intuition**

If we can reverse the second half of linked list, we can compare each value from left and right.

To do that, we will take 3 steps.

1. Find middle of the linked list
2. Reverse the second half of the list
3. Compare nodes one by one

**⭐️ You can watch video above with visualization.**

---

For step 2, the algorithm is exactly the same as the one used in LeetCode 206 (Reverse Linked List).

**[⭐️ 206. Reverse Linked List video is available from here](https://youtu.be/9TsQmdRAxT8)**

---

Thank you for reading my post.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/palindrome-linked-list/solutions/7530155/)_

```java
import java.util.*;

public class Solution0234_PalindromeLinkedList_Approach2 {
    public boolean isPalindrome(ListNode head) {
        List<Integer> arr = new ArrayList<>();

        while (head != null) {
            arr.add(head.val);
            head = head.next;
        }

        int left = 0;
        int right = arr.size() - 1;

        while (left < right) {
            if (!arr.get(left).equals(arr.get(right))) {
                return false;
            }
            left++;
            right--;
        }

        return true;        
    }
}
```

### 💡 Approach 3: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0234_PalindromeLinkedList_Approach3.java`](./Solution0234_PalindromeLinkedList_Approach3.java)

#### 📝 Explanation

**Key Idea and Approach**

1. **Two-pointer Technique**:
   - Use two pointers (`slow` and `fast`) to reach the midpoint of the list. `slow` advances one step at a time, while `fast` advances two steps.
   - When `fast` reaches the end, `slow` will be at the midpoint.

2. **Reverse the Second Half**:
   - Reverse the second half of the list starting from the midpoint.

3. **Compare Both Halves**:
   - Compare the first half with the reversed second half. If all corresponding elements are equal, the list is a palindrome.

4. **Restore Original List** (optional):
   - Reverse the second half again to restore the original order of the list (if needed).

---

**Algorithm Steps**

1. Use the two-pointer technique to find the middle of the linked list.
2. Reverse the second half of the list.
3. Compare the values in the first half with the reversed second half.
4. Return `true` if all values match, otherwise return `false`.

---

**Complexity Analysis**

- **Time Complexity**: O(n)
  - Finding the middle: O(n)
  - Reversing the second half: O(n/2)
  - Comparing the two halves: O(n/2)

- **Space Complexity**: O(1) (in-place operations, no extra space used).

---

**Code Implementation**

**C++**

---

**Java**

---

**Python 3**

---

**Example Walkthrough**

**Example 1**

**Input**: `[1, 2, 2, 1]`

1. Find the middle:
   - `slow` reaches the second `2`.
2. Reverse the second half:
   - Second half becomes `[1, 2]`.
3. Compare:
   - Compare `[1, 2]` and `[1, 2]`.

**Output**: `true`

---

**Example 2**

**Input**: `[1, 2]`

1. Find the middle:
   - `slow` reaches `2`.
2. Reverse the second half:
   - Second half remains `[2]`.
3. Compare:
   - Compare `[1]` and `[2]`.

**Output**: `false`

---

**Edge Cases**

1. Single node: Always a palindrome.
2. Two nodes: Check equality directly.
3. Large list: Efficient due to O(1) space and O(n) time.

_Explanation source: [original post](https://leetcode.com/problems/palindrome-linked-list/solutions/6082500/)_

```java
import java.util.*;

public class Solution0234_PalindromeLinkedList_Approach3 {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        // Find the middle of the list
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse the second half of the list
        ListNode prev = null, curr = slow;
        while (curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        // Compare the two halves
        ListNode first = head, second = prev;
        while (second != null) {
            if (first.val != second.val) return false;
            first = first.next;
            second = second.next;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0234_PalindromeLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0234_palindrome_linked_list/java/Solution0234_PalindromeLinkedList_Approach1Test.java)
- [`Solution0234_PalindromeLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0234_palindrome_linked_list/java/Solution0234_PalindromeLinkedList_Approach2Test.java)
- [`Solution0234_PalindromeLinkedList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0234_palindrome_linked_list/java/Solution0234_PalindromeLinkedList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
