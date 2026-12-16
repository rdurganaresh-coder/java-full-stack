<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1963 — Minimum Number of Swaps to Make the String Balanced

### *Stacks & Queues · Two Pointers, String, Stack, Greedy, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1963** | 🟡 Medium | Two Pointers, String, Stack, Greedy, Bracket Sequences | [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1.java`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1.java) · [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2.java`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2.java) · [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3.java`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` of **even** length `n`. The string consists of **exactly** `n / 2` opening brackets `'['` and `n / 2` closing brackets `']'`.

A string is called **balanced** if and only if:

  * It is the empty string, or
  * It can be written as `AB`, where both `A` and `B` are **balanced** strings, or
  * It can be written as `[C]`, where `C` is a **balanced** string.



You may swap the brackets at **any** two indices **any** number of times.

Return _the**minimum** number of swaps to make _`s` _**balanced**_.

**Example 1:**
    
    
    **Input:** s = "][]["
    **Output:** 1
    **Explanation:** You can make the string balanced by swapping index 0 with index 3.
    The resulting string is "[[]]".
    

**Example 2:**
    
    
    **Input:** s = "]]][[["
    **Output:** 2
    **Explanation:** You can do the following to make the string balanced:
    - Swap index 0 with index 4. s = "[]][][".
    - Swap index 1 with index 5. s = "[[][]]".
    The resulting string is "[[][]]".
    

**Example 3:**
    
    
    **Input:** s = "[]"
    **Output:** 0
    **Explanation:** The string is already balanced.
    

**Constraints:**

  * `n == s.length`
  * `2 <= n <= 10^6`
  * `n` is even.
  * `s[i]` is either `'[' `or `']'`.
  * The number of opening brackets `'['` equals `n / 2`, and the number of closing brackets `']'` equals `n / 2`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1.java`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition:**

We can discard the balanced components from our input string as they will not matter in balancing the string.  Now, after excluding them, we will find that all the unbalanced brackets look like this:

**]]]]]\u2026..[[[[[\u2026..**

Now, since we can swap any pair of brackets, the **optimal approach is to balance 2 sets of brackets at a time using 1 swap** (hinting at `result = total unbalanced / 2`, which we will handle for **even and odd lengths** together).  Take this for example:

So, following this, we will notice a pattern (try out the same with different number of mismatches to see the pattern):

So, our result (min. swaps) = **`(mismatches + 1) / 2`**

***The key here is to start balancing from the middle.***

**Update:** As suggested by quite a few people in the comments, here is the Space Optimized Approach which removes the need of the stack.  We will simply use a variable **`stack_size`** to keep track of mismatches.  If the current character is a **\'[\'**, then we increment **`stack_size`**, else, we decrement it only if it is **greater than 0** (meaning we have seen some valid [ brackets before, so this ] bracket is going to balance them out).  At the end, **`stack_size`** will contain the count of brackets which are not balanced, i.e **`[[[[[....`**.  *Code below:*

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/solutions/1390319/)_

```java
import java.util.*;

public class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1 {

    public int minSwaps(String s) {
        Stack<Character> stack = new Stack();
        int unbalanced = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            // If an opening bracket is encountered, push it in the stack.
            if (ch == '[') stack.push(ch);
            else {
                // If the stack is not empty, pop it.
                if (!stack.isEmpty()) stack.pop();
                // Otherwise increase the count of unbalanced brackets.
                else unbalanced++;
            }
        }
        return (unbalanced + 1) / 2;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2.java`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2.java)

```java
import java.util.*;

public class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2 {

    public int minSwaps(String s) {
        int stackSize = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            // If character is opening bracket, increment the stack size.
            if (ch == '[') stackSize++;
            else {
                // If the character is closing bracket, and we have an opening bracket, decrease
                // the stack size.
                if (stackSize > 0) stackSize--;
            }
        }
        return (stackSize + 1) / 2;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3.java`](./Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3.java)

```java
import java.util.*;

public class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3 {
    public int minSwaps(String s) {
        int extraClosingbrackets = 0, max = 0;
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i)== ']') {
                extraClosingbrackets++;
                max = Math.max(extraClosingbrackets, max);
            }
            else 
                extraClosingbrackets--;
        }

        return (max + 1) / 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1963_minimum_number_of_swaps_to_make_the_string_balanced/java/Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1Test.java)
- [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1963_minimum_number_of_swaps_to_make_the_string_balanced/java/Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2Test.java)
- [`Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1963_minimum_number_of_swaps_to_make_the_string_balanced/java/Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
