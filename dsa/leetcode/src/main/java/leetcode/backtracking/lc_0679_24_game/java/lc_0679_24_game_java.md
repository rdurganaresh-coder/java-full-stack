<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #679 — 24 Game

### *Backtracking · Array, Math, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#679** | 🔴 Hard | Array, Math, Backtracking | [`Solution0679_Problem24Game_Approach1.java`](./Solution0679_Problem24Game_Approach1.java) · [`Solution0679_Problem24Game_Approach2.java`](./Solution0679_Problem24Game_Approach2.java) · [`Solution0679_Problem24Game_Approach3.java`](./Solution0679_Problem24Game_Approach3.java) | [Open Problem](https://leetcode.com/problems/24-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `cards` of length `4`. You have four cards, each containing a number in the range `[1, 9]`. You should arrange the numbers on these cards in a mathematical expression using the operators `['+', '-', '*', '/']` and the parentheses `'('` and `')'` to get the value 24.

You are restricted with the following rules:

  * The division operator `'/'` represents real division, not integer division. 
    * For example, `4 / (1 - 2 / 3) = 4 / (1 / 3) = 12`.
  * Every operation done is between two numbers. In particular, we cannot use `'-'` as a unary operator. 
    * For example, if `cards = [1, 1, 1, 1]`, the expression `"-1 - 1 - 1 - 1"` is **not allowed**.
  * You cannot concatenate numbers together 
    * For example, if `cards = [1, 2, 1, 2]`, the expression `"12 + 12"` is not valid.



Return `true` if you can get such expression that evaluates to `24`, and `false` otherwise.

**Example 1:**
    
    
    **Input:** cards = [4,1,8,7]
    **Output:** true
    **Explanation:** (8-4) * (7-1) = 24
    

**Example 2:**
    
    
    **Input:** cards = [1,2,1,2]
    **Output:** false
    

**Constraints:**

  * `cards.length == 4`
  * `1 <= cards[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: 24 Game | O (1) | Java | C++ | C | C# | Python3 | JavaScript | Go — [`Solution0679_Problem24Game_Approach1.java`](./Solution0679_Problem24Game_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- At every step, pick two numbers a and b.
- Replace them with all possible results of a op b.
- Keep repeating until only one number remains.
- If that number ≈ 24, return true.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Convert input cards into a List<Double> (to handle division properly).

2. Use DFS + backtracking:
-  If only one number remains:
Check if it’s approximately 24 (within small epsilon, 1e-6).
- Otherwise:
Pick any two numbers a, b.
Remove them, compute all possible results (a+b, a-b, b-a, a*b, a/b, b/a).
- Recurse with the new list.
- Backtrack.
3. If any recursive branch yields 24, return true.
**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/24-game/solutions/7093770/)_

```java
import java.util.*;

public class Solution0679_Problem24Game_Approach1 {
    final double EPS = 1e-6;

    public boolean judgePoint24(int[] cards) {
        List<Double> nums = new ArrayList<>();
        for (int n : cards) nums.add((double) n);
        return dfs(nums);
    }

    private boolean dfs(List<Double> nums) {
        if (nums.size() == 1) {
            return Math.abs(nums.get(0) - 24.0) < EPS;
        }
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i+1; j < nums.size(); j++) {
                if (i == j) continue;
                List<Double> next = new ArrayList<>();
                for (int k = 0; k < nums.size(); k++) {
                    if (k != i && k != j) next.add(nums.get(k));
                }
                for (double val : compute(nums.get(i), nums.get(j))) {
                    next.add(val);
                    if (dfs(next)) return true;
                    next.remove(next.size() - 1);
                }
            }
        }
        return false;
    }

    private List<Double> compute(double a, double b) {
        List<Double> res = new ArrayList<>();
        res.add(a + b);
        res.add(a - b);
        res.add(b - a);
        res.add(a * b);
        if (Math.abs(b) > EPS) res.add(a / b);
        if (Math.abs(a) > EPS) res.add(b / a);
        return res;
    }
}
```

### 💡 Approach 2: Easy Solution || Example Walkthrough — [`Solution0679_Problem24Game_Approach2.java`](./Solution0679_Problem24Game_Approach2.java)

#### 📝 Explanation

**LeetCode 679. 24 Game**

**Problem Statement**

You are given an integer array `cards` of length 4. Each element is a number in the range `[1, 9]`. You should arrange the numbers on these cards in a mathematical expression using the operators `['+', '-', '*', '/']` and parentheses `(` and `)` so that the expression evaluates to 24.

**Rules**

* The division operator `/` represents **real division**, not integer division.
* Every operation must be between **two numbers** (no unary minus like `-1`).
* You cannot concatenate numbers (e.g., `12` from `1` and `2`).

Return `true` if such an expression exists, otherwise return `false`.

---

**Intuition & Approach**

* The task is to check if four numbers can be combined using `+ - * /` to make 24.
* Use **recursion with backtracking**:

  1. If only one number remains, check if it is approximately 24 (within a tolerance for floating-point precision).
  2. Otherwise, pick any two numbers `(a, b)` and replace them with the result of one operation.
  3. Try all valid operations: `a+b`, `a-b`, `b-a`, `a*b`, `a/b` (if `b != 0`), `b/a` (if `a != 0`).
  4. Recurse with the new list until only one number remains.
* This naturally explores all ways of placing parentheses, since different recursive orders correspond to different parenthesizations.

---

**Example Walkthrough**

Suppose `cards = [4, 1, 8, 7]`:

1. Pick `(8, 7)`:

   * Possible results: `15, 1, -1, 56, 1.14, 0.875`.
   * Choose `8 - 7 = 1`. Now list is `[4, 1, 1]`.

2. Pick `(4, 1)`:

   * Results: `5, 3, -3, 4, 4, 0.25`.
   * Choose `4 - 1 = 3`. Now list is `[3, 1]`.

3. Pick `(3, 1)`:

   * Results: `4, 2, -2, 3, 3, 0.333`.
   * Choose `3 * 1 = 3`. Now list is `[3]` → not 24.

Exploring further branches eventually finds:

So the answer is `true`.

---

**Complexity Analysis**

* **General case (n numbers)**: The recursion explores all pairings and operators, which is roughly `O(4^n * n^2)`.
* **Here (n = 4 fixed)**: The search space is bounded and constant. So the solution runs in **O(1)** time with **O(1)** space.

---

**🙌 Found this helpful?**

**Give it an upvote!**

 ---

**Solution**

---

**Key Takeaways**

* Recursion explores all possible ways to combine numbers.
* Both orders for subtraction and division must be tested.
* Floating-point tolerance (`1e-6`) ensures precision.
* Example `[4, 1, 8, 7]` works since `((8 - 4) * (7 - 1)) = 24`.
* With only 4 numbers, the brute force recursive solution is efficient.

---

**🙌 Found this helpful?**

**Give it an upvote!**

---

> Happy coding! 🚀

_Explanation source: [original post](https://leetcode.com/problems/24-game/solutions/7094035/)_

```java
import java.util.*;

public class Solution0679_Problem24Game_Approach2 {
    public boolean judgePoint24(int[] cards) {
        List<Double> nums = new ArrayList<>();
        for (int card : cards) nums.add((double) card);
        return solve(nums);
    }

    private boolean solve(List<Double> nums) {
        if (nums.size() == 1) {
            return Math.abs(nums.get(0) - 24.0) < 1e-6;
        }

        int n = nums.size();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                List<Double> next = new ArrayList<>();
                for (int k = 0; k < n; k++) {
                    if (k != i && k != j) next.add(nums.get(k));
                }

                double a = nums.get(i), b = nums.get(j);
                List<Double> results = new ArrayList<>();
                results.add(a + b);
                results.add(a - b);
                results.add(b - a);
                results.add(a * b);
                if (Math.abs(b) > 1e-6) results.add(a / b);
                if (Math.abs(a) > 1e-6) results.add(b / a);

                for (double val : results) {
                    next.add(val);
                    if (solve(next)) return true;
                    next.remove(next.size() - 1);
                }
            }
        }
        return false;
    }
}
```

### 💡 Approach 3: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution0679_Problem24Game_Approach3.java`](./Solution0679_Problem24Game_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**🃏 What's This All About?**

Imagine you're dealt 4 playing cards (each with numbers 1-9). Your goal is to combine them using addition (+), subtraction (-), multiplication (×), or division (÷) to make the number 24. This code is like a super-smart friend who tries every possible way to combine your cards to reach 24.

**Example:** With cards [4, 1, 8, 7], one solution is: (8 - (4 ÷ (1 + 7))) = 24

**🔍 Code Breakdown (Line by Line)**

**🧙 The Magical Solver Function**

**🔄 Trying All Possible Combinations**

**➕➖✖️➗ Trying All Operations**

**🏃‍♂️ Step-by-Step Example Walkthrough**

Let's see how this works with cards [4, 1, 8, 7]. Here's a simplified path to one solution:

| Step | Numbers Pool       | Operation | New Number | Remaining Numbers |
|------|--------------------|-----------|------------|--------------------|
| 1    | [4, 1, 8, 7]       | 1 + 7     | 8          | [4, 8, 8]          |
| 2    | [4, 8, 8]          | 8 / 8     | 1          | [4, 1]             |
| 3    | [4, 1]             | 4 / 1     | 4          | [4]                |
| 4    | [4]                | -         | -          | 4 ≠ 24 → Backtrack |
| ...  | ...                | ...       | ...        | ...                |
| N    | [8, 4, 1, 7]       | 8 - (4/(1+7)) | 7.5    | [7.5] → 7.5 ≠ 24   |

**⏱️ Time & Space Complexity Explained**

**Time Complexity:** O(1)

**Space Complexity:** O(1)

**🏗️ How It Works - The Big Picture**

1. **Start** with your 4 numbers
2. **Pick any two numbers** and try every operation on them
3. **Replace** those two numbers with the result
4. **Repeat** with the new set of numbers
5. **Check** if you reach 24 with the last number
6. **Backtrack** if a path doesn't work and try different operations

_Explanation source: [original post](https://leetcode.com/problems/24-game/solutions/7094797/)_

```java
import java.util.*;

public class Solution0679_Problem24Game_Approach3 {
    // We're aiming for 24, and we'll accept answers very close to it (like 23.99999)
    private static final double TARGET = 24.0;
    private static final double EPSILON = 1e-6; // Tiny margin for floating-point errors

    public boolean judgePoint24(int[] cards) {
        // Convert our cards to a list of numbers we can work with
        List<Double> nums = new ArrayList<>();
        for (int card : cards) {
            nums.add((double) card); // Turn each card into a decimal number
        }
        // Start the solving
        return solve(nums);
    }
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0679_Problem24Game_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0679_24_game/java/Solution0679_Problem24Game_Approach1Test.java)
- [`Solution0679_Problem24Game_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0679_24_game/java/Solution0679_Problem24Game_Approach2Test.java)
- [`Solution0679_Problem24Game_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0679_24_game/java/Solution0679_Problem24Game_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
