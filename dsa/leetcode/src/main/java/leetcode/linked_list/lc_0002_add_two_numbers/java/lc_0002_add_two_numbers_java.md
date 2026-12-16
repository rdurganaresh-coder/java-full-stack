<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2 — Add Two Numbers

### *Linked Lists · Linked List, Math, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2** | 🟡 Medium | Linked List, Math, Recursion | [`Solution0002_AddTwoNumbers_Approach1.java`](./Solution0002_AddTwoNumbers_Approach1.java) · [`Solution0002_AddTwoNumbers_Approach2.java`](./Solution0002_AddTwoNumbers_Approach2.java) · [`Solution0002_AddTwoNumbers_Approach3.java`](./Solution0002_AddTwoNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/add-two-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **non-empty** linked lists representing two non-negative integers. The digits are stored in **reverse order** , and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

**Example 1:**

![](./images/lc_0002_add_two_numbers_img1.jpg)
    
    
    **Input:** l1 = [2,4,3], l2 = [5,6,4]
    **Output:** [7,0,8]
    **Explanation:** 342 + 465 = 807.
    

**Example 2:**
    
    
    **Input:** l1 = [0], l2 = [0]
    **Output:** [0]
    

**Example 3:**
    
    
    **Input:** l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
    **Output:** [8,9,9,9,0,0,0,1]
    

**Constraints:**

  * The number of nodes in each linked list is in the range `[1, 100]`.
  * `0 <= Node.val <= 9`
  * It is guaranteed that the list represents a number that does not have leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple addition algorithm - Python, JavaScript, Java and C++ — [`Solution0002_AddTwoNumbers_Approach1.java`](./Solution0002_AddTwoNumbers_Approach1.java)

#### 📝 Explanation

**Intuition**

Simply calculate addition with a few points.

**Solution Video Link**

**[⭐️ Add Two number video is available from here](https://youtu.be/DFDTaCGlzTY)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

This question is very simple. All we have to do is just to calculate node values from `l1` and `l2`. Let's think about this case.

In the case, output should be

We will implement simple algorithm and create a new LinkedList.

First of all, we create dummy node with value `0`(you can put any number instead of 0).

We copy dummy pointer and create result pointer. I'll explain why we need result pointer later.

Basically, we calculate addition with values from `l1` and `l2` at the same index. Let's begin.

We got 7 as a total, so we create a new node with `7` and then connect it with `node 0`.

We move dummy pointer to the next node(= `7`) so that we can connect the next new node easily after `7`.

Let's calculate addition with the next values.

We got `10`. In that case, we want to put `0` for current digit. How can we put `0`?

---

⭐️ Points

Simply, we use remainder divided by `10`.

For example,

You can use it when total is one digit. For example, previous digit 2 + 5 = 7

---

We have one more important thing. We have carry for a next digit, because total of current digit is `10`. How can we calculate the carry?

---

⭐️ Points

Just divide total by `10`, but this time we use `//` in Python.

For example,

Now, we can get `0` for the current digit and carry `1` for the next digit, so we create a new node with `0` and then connect it with `node 7` and move dummy pointer to `node 0`

Next

Now, we can get `4` for the current digit and carry `0` for the next digit, so we create a new node with `4` and then connect it with `node 0` and move dummy pointer to `node 4`

We finish iteration. Problem here is that dummy pointer is at `node 4` but we want to return `7 → 0 → 4`, how can we return the whole new list?

---

⭐️ Points

Luckily, we have result pointer that is pointing to the first `node 0`. That is a reason why we copy dummy pointer and create result pointer at first.

---

We should return `r.next`(= `node 7`).

Let me add one more explanation. This is about conditions to continue calculating addition. To understand it, let's add `7` to the second list after `6`.

In this case, `1 + 3 + 7` creates carry, so we should add `node 1` at last. From this example, we have 3 conditions to continue calculating.

---

⭐️ Points

If list 1 has a value(= not null) or list 2 has a value(= not null) or we have a carry, then we continue to calculate addtion.

In the solution code, I use `while` instead of `if`.

---

Easy😄!
Let's see solution codes and step by step algorithm!

---

**[⭐️ What Add Two Numbers Teaches Us About Problem Solving video is available from here](https://youtu.be/raFXPh82Bc4)**

---

**Solution Codes**

**Step by step algorithm**

1. **Initialization**: Initialize a dummy node and a result pointer to the dummy node. Also, set `total` and `carry` variables to 0.

2. **Traversing Lists**: Traverse through both linked lists (`l1` and `l2`) until either of them or the carry has a value.

3. **Calculating Sum**: At each iteration, calculate the total sum of corresponding digits from `l1`, `l2`, and the carry.

4. **Extracting Digit and Carry**: Extract the digit by taking the modulo 10 of the total sum and update the carry for the next iteration by dividing the total sum by 10.

5. **Creating New Node**: Create a new ListNode with the extracted digit and attach it to the result linked list.

6. **Return Result**: Finally, return the next node of the dummy node, which contains the head of the resultant linked list.

This algorithm effectively adds two numbers represented as linked lists, considering carryovers at each step.

**Complexity**

- Time complexity: $$O(n)$$
`n` is number of nodes in longer list `l1` or `l2`.

- Space complexity:$$O(n)$$ or $$O(1)$$
If we count new list we create, that is $$O(n)$$. If we don't count, that is $$O(1)$$

---

---

**Next Question**

**[⭐️ Longest Substring Without Repeating Characters video is available from here](https://youtu.be/n4zCTMh03_M)**

---

_Explanation source: [original post](https://leetcode.com/problems/add-two-numbers/solutions/5184763/)_

```java
import java.util.*;

public class Solution0002_AddTwoNumbers_Approach1 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode res = dummy;
        int total = 0, carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            total = carry;

            if (l1 != null) {
                total += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                total += l2.val;
                l2 = l2.next;
            }

            int num = total % 10;
            carry = total / 10;
            dummy.next = new ListNode(num);
            dummy = dummy.next;
        }

        return res.next;        
    }
}
```

### 💡 Approach 2: ➕➕ "Add Two Numbers Like a Pro! 🔥 Beat 100% With This Carry-Over Trick! 🚀🧠 #LeetCode2" — [`Solution0002_AddTwoNumbers_Approach2.java`](./Solution0002_AddTwoNumbers_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We’re given two non-empty linked lists representing two non-negative integers, where each node contains a single digit and the digits are stored in reverse order.

We need to add the two numbers digit by digit, just like how you do addition by hand — carry over if the sum of two digits ≥ 10.

✅ Traverse both lists together, add corresponding digits and carry, create a new node for each digit of the result.
✅ If a carry remains at the end, add an extra node
**Approach**

<!-- Describe your approach to solving the problem. -->
Initialize a dummy head to simplify handling the head of the result list.

Use a pointer current starting at dummy head.

Initialize carry = 0.

While either l1 or l2 has digits left or carry > 0:

Add current digits of l1 and l2 plus carry.

Compute carry = sum / 10 and the current digit as sum % 10.

Create a new node with that digit and move current forward.

Advance l1 and l2 if they’re not null.

Return dummy.next (skipping dummy head).
**Complexity**

- Time complexity:O(max(m,n))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(max(m,n))
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/add-two-numbers/solutions/6986553/)_

```java
import java.util.*;

public class Solution0002_AddTwoNumbers_Approach2 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;
        }

        return dummy.next;
    }
}
```

### 💡 Approach 3: 🌟 "Best Solution Ever! 🚀 Python, Java, C++, C, JavaScript, Go, C#, Kotlin, TypeScript, Swift 💻🌟" — [`Solution0002_AddTwoNumbers_Approach3.java`](./Solution0002_AddTwoNumbers_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

The problem requires adding two numbers represented as linked lists, where each node contains a single digit. The digits are stored in reverse order, meaning the head represents the least significant digit. The goal is to return a new linked list representing the sum of these numbers, also in reverse order.

We need to traverse both linked lists while summing corresponding digits, taking care of carrying over when the sum exceeds 9. Once both lists are fully processed, if there is still a carry, it should be added as a new node at the end.

---

**🚀 Approach**

1. **Initialize a dummy node**: This is useful to simplify the list construction and avoid special handling of the head node.
2. **Use a pointer `temp`** to construct the new list.
3. **Iterate through both linked lists**:
    - At each step, add the corresponding digits from `l1` and `l2`. If a list is shorter, assume the missing digits are 0.
    - Keep track of the carry for sums greater than 9.
    - Append the result (sum modulo 10) to the new list.
4. **After the loop**:
    - If there is still a carry, append it as the last node.
5. **Return the next node of the dummy node**, which is the actual head of the new list.

---

**📊 Complexity**

- **Time Complexity**:
  $$O(\max(L1, L2))$$, where \(L1\) and \(L2\) are the lengths of the two linked lists. We traverse both lists once.

- **Space Complexity**:
  $$O(\max(L1, L2))$$, as we are creating a new linked list of at most the same length.

---

**📖 Dry Run Example**

**Input**:
`l1 = [2, 4, 3]`, `l2 = [5, 6, 4]`

**Steps**:
1. **Initialize**:
   - `dummy = ListNode(0)`, `carry = 0`
   - `l1 = [2, 4, 3]`, `l2 = [5, 6, 4]`

2. **First Iteration** (Adding `2` and `5`):
   - Sum = `2 + 5 + 0 = 7`, carry = 0
   - Create node with value `7` and move both `l1` and `l2` to the next nodes.

3. **Second Iteration** (Adding `4` and `6`):
   - Sum = `4 + 6 + 0 = 10`, carry = 1
   - Create node with value `0`, carry = 1, and move both `l1` and `l2` to the next nodes.

4. **Third Iteration** (Adding `3` and `4`):
   - Sum = `3 + 4 + 1 = 8`, carry = 0
   - Create node with value `8` and move both `l1` and `l2` to `None`.

5. **Result**:
   The new linked list is `[7, 0, 8]`.

---

**💻 Code in Multiple Languages**

**🐍 Python**

---

**☕ Java**

---

**⚙️ C++**

---

**💻 C**

---

**🌐 JavaScript**

---

**🐹 Go**

---

**💼 C**

---

**📝 Kotlin**

---

**🔗 TypeScript**

---

**🍏 Swift**

---

_Explanation source: [original post](https://leetcode.com/problems/add-two-numbers/solutions/6260654/)_

```java
import java.util.*;

public class Solution0002_AddTwoNumbers_Approach3 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode temp = dummy;
        int carry = 0;
        
        while (l1 != null || l2 != null || carry != 0) {
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;
            
            int sum = val1 + val2 + carry;
            carry = sum / 10;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;
            
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }
        
        return dummy.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0002_AddTwoNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0002_add_two_numbers/java/Solution0002_AddTwoNumbers_Approach1Test.java)
- [`Solution0002_AddTwoNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0002_add_two_numbers/java/Solution0002_AddTwoNumbers_Approach2Test.java)
- [`Solution0002_AddTwoNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0002_add_two_numbers/java/Solution0002_AddTwoNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
