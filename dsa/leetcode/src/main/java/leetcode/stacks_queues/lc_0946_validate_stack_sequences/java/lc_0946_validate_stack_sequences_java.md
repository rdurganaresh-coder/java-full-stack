<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #946 — Validate Stack Sequences

### *Stacks & Queues · Array, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#946** | 🟡 Medium | Array, Stack, Simulation | [`Solution0946_ValidateStackSequences.java`](./Solution0946_ValidateStackSequences.java) | [Open Problem](https://leetcode.com/problems/validate-stack-sequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays `pushed` and `popped` each with distinct values, return `true` _if this could have been the result of a sequence of push and pop operations on an initially empty stack, or_`false` _otherwise._

**Example 1:**
    
    
    **Input:** pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
    **Output:** true
    **Explanation:** We might do the following sequence:
    push(1), push(2), push(3), push(4),
    pop() -> 4,
    push(5),
    pop() -> 5, pop() -> 3, pop() -> 2, pop() -> 1
    

**Example 2:**
    
    
    **Input:** pushed = [1,2,3,4,5], popped = [4,3,5,1,2]
    **Output:** false
    **Explanation:** 1 cannot be popped before 2.
    

**Constraints:**

  * `1 <= pushed.length <= 1000`
  * `0 <= pushed[i] <= 1000`
  * All the elements of `pushed` are **unique**.
  * `popped.length == pushed.length`
  * `popped` is a permutation of `pushed`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0946_ValidateStackSequences.java`](./Solution0946_ValidateStackSequences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

How\'s going ladies n gentlemen, today we are going to solve another coolest problem i.e. **Validate Stack Sequences**

Let\'s take one example,

**Input**: pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
**Output**: true

The very first thought came in your mind after looking at this problem is let\'s solve it using Stack. So, ya we\'ll solve it using stack as well.

Let\'s understand it Visually:-

**Let\'s code it up,**

**Java**

**C++**

ANALYSIS:-
* **Time Complexity :-** BigO(N)

* **Space Complexity :-** BigO(N)

`Let\'s reduce it space complexity, we\'ll not gonna use stack. Instead we\'ll use Array as a stack & play with pointer :-`

Instead of using stack we gonna using **pushed as the stack.**

Everything is, Same as above, the only difference is rather than using a new stack we can use the pushed ARRAY as a stack, using a pointer i. `Initially i = 0`, that means stack is empty.

**Let\'s code it :-**

**Java**

**C++**

ANALYSIS:-
* **Time Complexity :-** BigO(N)

* **Space Complexity :-** BigO(1) extra space, O(N) modified space

_Explanation source: [original post](https://leetcode.com/problems/validate-stack-sequences/solutions/1853250/)_

```java
import java.util.*;

public class Solution0946_ValidateStackSequences {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> stack = new Stack<>();

        int i = 0;
        for (int value : pushed) {
            stack.push(value);

            while (i < popped.length && !stack.isEmpty() && stack.peek() == popped[i]) {
                stack.pop();
                i++;
            }
        }

        return stack.isEmpty();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0946_ValidateStackSequencesTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0946_validate_stack_sequences/java/Solution0946_ValidateStackSequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
