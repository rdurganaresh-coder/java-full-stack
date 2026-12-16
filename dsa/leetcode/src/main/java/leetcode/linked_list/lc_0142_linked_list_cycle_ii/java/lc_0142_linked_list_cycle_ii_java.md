<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #142 — Linked List Cycle II

### *Linked Lists · Hash Table, Linked List, Two Pointers, Floyd's Cycle Finding Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#142** | 🟡 Medium | Hash Table, Linked List, Two Pointers, Floyd's Cycle Finding Algorithm | [`Solution0142_LinkedListCycleIi_Approach1.java`](./Solution0142_LinkedListCycleIi_Approach1.java) · [`Solution0142_LinkedListCycleIi_Approach2.java`](./Solution0142_LinkedListCycleIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/linked-list-cycle-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a linked list, return _the node where the cycle begins. If there is no cycle, return_`null`.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the `next` pointer. Internally, `pos` is used to denote the index of the node that tail's `next` pointer is connected to (**0-indexed**). It is `-1` if there is no cycle. **Note that** `pos` **is not passed as a parameter**.

**Do not modify** the linked list.

**Example 1:**

![](./images/lc_0142_linked_list_cycle_ii_img1.png)
    
    
    **Input:** head = [3,2,0,-4], pos = 1
    **Output:** tail connects to node index 1
    **Explanation:** There is a cycle in the linked list, where tail connects to the second node.
    

**Example 2:**

![](./images/lc_0142_linked_list_cycle_ii_img2.png)
    
    
    **Input:** head = [1,2], pos = 0
    **Output:** tail connects to node index 0
    **Explanation:** There is a cycle in the linked list, where tail connects to the first node.
    

**Example 3:**

![](./images/lc_0142_linked_list_cycle_ii_img3.png)
    
    
    **Input:** head = [1], pos = -1
    **Output:** no cycle
    **Explanation:** There is no cycle in the linked list.
    

**Constraints:**

  * The number of the nodes in the list is in the range `[0, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`
  * `pos` is `-1` or a **valid index** in the linked-list.



**Follow up:** Can you solve it using `O(1)` (i.e. constant) memory?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】3 solutions - Two pointer, Set and Recursion — [`Solution0142_LinkedListCycleIi_Approach1.java`](./Solution0142_LinkedListCycleIi_Approach1.java)

#### 📝 Explanation

**Intuition**

Using two pointers.

---

**Solution Video**

■ Timeline of the video

`0:03` Explain key points
`4:33` Coding
`6:21` Time Complexity and Space Complexity
`6:34` Explain key points for the second solution
`6:34` Coding for the second solution
`9:14` Time Complexity and Space Complexity for the second solution
`9:34` Coding for the third solution
`10:36` Time Complexity and Space Complexity for the third solution

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

We have to solve this question with $$O(1)$$ space but it's good idea to have multipe idea in real interview, so let me share 3 ways to sove this quesiton. The first solution meets $$O(1)$$ space.

**Solution 1**

We have to find starting node of cycle, so the first point of algorithm is

---

⭐️ Points

Check if we have a cycle in the linked list.

---

No wonder.

**How can we detect cycle in the linked list?**

We use the same idea of  Linked List Cycle.

---

We use two pointers. One is `slow` pointer moving once everytime. The other is `fast` pointer moving

ce everytime.

`fast` pointer is always ahead of `slow` pointer, so if they meet each other at some point, we are sure there is a cycle in the linked list.

Let's see one by one with the example above.

Move once.

They are different. Let's continue.

They are different. Let's continue.

They are different. Let's continue.

The are pointing the same node. **We are sure we have a cycle in the list.**

---

⭐️ Points

How come we are sure we have the cycle?

That's because if we don't have the cycle in the list, we have `null` at some point. In that case, `fast` pointer will reach `null` first. But it goes nowhere from `null`. That means the linked list doesn't have the cycle.

But this case above, `fast` pointer go around the cycle, then come back to node `3`. The `fast` pointer caught up with the `slow` pointer from behind.

---

Now `slow` and `fast` are at node `5`. If one of pointers moves distance `C`, we can return node `3` as a result.

But problem is solution code never know how long distance `C` is, so we have to prove that one of pointers move exact distance `C`.

To prove that, let's think about distance of `slow` and distance of `fast`.

Since `slow` pointer move once and `fast` pointer move twice, formula below is valid.

Let's simplify the formula.

Actually, distance `A` and distance `C` are the same. That's why if one of pointers goes back to `head` node and `slow` poniter and `fast` pointer move once everytime, We will reach starting node of the cycle, because distance `A` and distance `C` are the same.

**If they meet each other at some point, that means that node is end of distance `A` and distance `C`. We can move distance C exactly.**

Let's update `fast` with `head`.

Let's move one by one.

They meet at node `3`, that means node `3` is starting node of the cycle.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. Initialization**

- Two pointers, `slow` and `fast`, are initialized to the head of the linked list.
- The `slow` pointer will move one step at a time, while the `fast` pointer will move two steps at a time.
- This sets up the pointers for the cycle detection process.

---

**2. Cycle Detection Loop**

- **Purpose**: To check if a cycle exists in the linked list.
- **Logic**:
  - `while fast and fast.next`: Ensures the `fast` pointer does not encounter a `None` value (end of the list). If it does, the list has no cycle.
  - `slow = slow.next`: Moves the `slow` pointer one step forward.
  - `fast = fast.next.next`: Moves the `fast` pointer two steps forward.
  - `if slow == fast`: Checks if the `slow` and `fast` pointers meet. If they do, a cycle is detected.

---

**3. Handle Case with No Cycle**

- If the `while` loop ends without detecting a cycle (`fast` or `fast.next` becomes `None`), the `else` block is executed.
- **Returns**: `None`, indicating no cycle exists in the linked list.

---

**4. Reset Fast Pointer**

- If a cycle is detected, the `fast` pointer is reset to the head of the linked list.
- This sets up the next phase of the algorithm to determine the start of the cycle.

---

**5. Find the Start of the Cycle**

- **Purpose**: To find the node where the cycle begins.
- **Logic**:
  - Both `fast` and `slow` pointers now move one step at a time.
  - They will eventually meet at the start of the cycle because:
    - The distance from the head to the start of the cycle equals the distance the `slow` pointer has left to traverse after detection.

---

**6. Return the Start of the Cycle**

- At this point, `fast` and `slow` meet at the node where the cycle begins.
- **Returns**: The node where the cycle starts.

---

**Solution 2**

Simply if we add nodes we find to `Set`, we will find starting node of the cycle, because if we have the cycle in the list, we go back to some node again.

Let's see one by one. Let's say `seen`.

Let's add node `1`. But before that, check if we have node `1` in `seen`.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

---

**1. Initialize a Set**

- **Purpose**: Create an empty set `seen` to store references to nodes that have already been visited.
- **Why a Set?** The set allows for quick lookup (\( O(1) \)) to check if a node has been visited.

---

**2. Iterate Through the Linked List**

- **Purpose**: Begin traversing the linked list starting from the `head`.
- The `while head` condition ensures the loop continues until we reach the end of the list (`head == None`).

---

**3. Check if the Current Node is in the Set**

- **Purpose**: Determine if the current node (`head`) has already been visited.
- **Logic**:
  - If the node is found in the `seen` set, it means we have encountered a cycle.
  - **Return**: The current node, which is the starting point of the cycle.

---

**4. Add the Current Node to the Set**

- **Purpose**: Mark the current node as visited by adding it to the `seen` set.
- **Logic**: This ensures that if we revisit this node in the future, we can detect the cycle.

---

**5. Move to the Next Node**

- **Purpose**: Advance the `head` pointer to the next node in the linked list.
- **Logic**: This continues the traversal of the linked list.

---

**6. Return `None` if No Cycle is Detected**

- **Purpose**: If the loop exits because `head` becomes `None`, it means we reached the end of the list without finding a cycle.
- **Return**: `None`, indicating there is no cycle.

---

**Solution 3**

Basic idea is the same as solution 2, but we can solve this question with recursion.

**Step by Step Algorithm**

---

**1. Initialize a Set**

- **Purpose**: A set named `seen` is created to store nodes that have already been visited.
- **Why a Set?** Sets provide efficient \( O(1) \) time complexity for insertion and lookup, making it suitable for cycle detection.

---

**2. Define the Recursive Function `find`**

- **Purpose**: The `find` function recursively checks for a cycle in the linked list.

---

**Breakdown of `find` Function**

**Case 1: Base Case - Reached the End of the List**

- **Logic**: If `node` is `None`, it means the end of the linked list is reached. No cycle exists.
- **Return**: `None`, indicating there is no cycle.

---

**Case 2: Cycle Detected**

- **Logic**: If the current node is already in the `seen` set, it means the node has been revisited, indicating a cycle.
- **Return**: The current node (`node`), which is the starting point of the cycle.

---

**Case 3: Add Node to the Set and Recur**

- **Logic**: If the node is not in `seen`, it is added to the set, marking it as visited.
- The function then recurs with the next node (`node.next`) in the linked list.

---

**3. Call the Recursive Function**

- **Purpose**: The recursion begins with the head of the linked list as the input to `find`.
- The function will continue recursively traversing the linked list until a cycle is found or the end of the list is reached.

---

Thank you for reading my post.

**■ Subscribe URL**

**■ Other Linked List question**

**206 - Reverse Linked List**

_Explanation source: [original post](https://leetcode.com/problems/linked-list-cycle-ii/solutions/6750409/)_

```java
import java.util.*;

public class Solution0142_LinkedListCycleIi_Approach1 {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) break;
        }

        if (fast == null || fast.next == null) return null;

        fast = head;
        while (fast != slow) {
            fast = fast.next;
            slow = slow.next;
        }

        return slow;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0142_LinkedListCycleIi_Approach2.java`](./Solution0142_LinkedListCycleIi_Approach2.java)

```java
import java.util.*;

public class Solution0142_LinkedListCycleIi_Approach2 {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                break;
            }
        }

        if (fast == null || fast.next == null) {
            return null;
        }

        ListNode slow2 = head;
        while (slow != slow2) {
            slow = slow.next;
            slow2 = slow2.next;
        }
        return slow;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0142_LinkedListCycleIi_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0142_linked_list_cycle_ii/java/Solution0142_LinkedListCycleIi_Approach1Test.java)
- [`Solution0142_LinkedListCycleIi_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0142_linked_list_cycle_ii/java/Solution0142_LinkedListCycleIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
