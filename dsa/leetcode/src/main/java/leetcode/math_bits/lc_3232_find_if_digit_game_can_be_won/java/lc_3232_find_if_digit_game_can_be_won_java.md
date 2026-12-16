<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3232 — Find if Digit Game Can Be Won

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3232** | 🟢 Easy | Array, Math | [`Solution3232_FindIfDigitGameCanBeWon_Approach1.java`](./Solution3232_FindIfDigitGameCanBeWon_Approach1.java) · [`Solution3232_FindIfDigitGameCanBeWon_Approach2.java`](./Solution3232_FindIfDigitGameCanBeWon_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-if-digit-game-can-be-won/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

Alice and Bob are playing a game. In the game, Alice can choose **either** all single-digit numbers or all double-digit numbers from `nums`, and the rest of the numbers are given to Bob. Alice wins if the sum of her numbers is **strictly greater** than the sum of Bob's numbers.

Return `true` if Alice can win this game, otherwise, return `false`.

**Example 1:**

**Input:** nums = [1,2,3,4,10]

**Output:** false

**Explanation:**

Alice cannot win by choosing either single-digit or double-digit numbers.

**Example 2:**

**Input:** nums = [1,2,3,4,5,14]

**Output:** true

**Explanation:**

Alice can win by choosing single-digit numbers which have a sum equal to 15.

**Example 3:**

**Input:** nums = [5,5,5,25]

**Output:** true

**Explanation:**

Alice can win by choosing double-digit numbers which have a sum equal to 25.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 99`

---

## ☕ Java Solutions

### 💡 Approach 1: 🎯 Alice vs Numbers – Can She Win? – Accurate & Beginner-Friendly ✅ — [`Solution3232_FindIfDigitGameCanBeWon_Approach1.java`](./Solution3232_FindIfDigitGameCanBeWon_Approach1.java)

#### 📝 Explanation

**Title: 🎯 Alice vs Numbers – Can She Win? – Accurate & Beginner-Friendly ✅**

**Intuition**

We need to determine if Alice can win a game based on the array of numbers:
- Numbers with more than one digit contribute to `dd` (double-digit sum).
- Numbers with a single digit contribute to `sd` (single-digit sum).
- Alice wins if the absolute difference `abs(dd - sd)` is greater than 0.

**Approach**

- Initialize `dd` and `sd` as 0.
- Traverse the array:
  - If the number has more than one digit (`i // 10 != 0`), add it to `dd`.
  - Otherwise, add it to `sd`.
- Return `True` if `abs(dd - sd) > 0`, else `False`.

**Complexity**

- Time complexity: $$O(n)$$✅
  We traverse the array once.
- Space complexity: $$O(1)$$✅
  Only two variables are used.

**Code (C++)✅**

**Code (Python)✅**

**Code (Java)✅**

**Code (C)✅**

_Explanation source: [original post](https://leetcode.com/problems/find-if-digit-game-can-be-won/solutions/7208089/)_

```java
import java.util.*;

public class Solution3232_FindIfDigitGameCanBeWon_Approach1 {
    public boolean canAliceWin(int[] nums) {
        int dd = 0, sd = 0;
        for(int i : nums) {
            if(i / 10 != 0) dd += i;
            else sd += i;
        }
        return Math.abs(dd - sd) > 0;
    }
}
```

### 💡 Approach 2: Beats 100% Runtime 0ms. JAVA Easy Solution Beginner level. — [`Solution3232_FindIfDigitGameCanBeWon_Approach2.java`](./Solution3232_FindIfDigitGameCanBeWon_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-if-digit-game-can-be-won/solutions/6710141/)_

```java
import java.util.*;

public class Solution3232_FindIfDigitGameCanBeWon_Approach2 {
    public boolean canAliceWin(int[] nums) {
        int sum1 = 0;
        int sum2 = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]<10){
                sum1 += nums[i];
            }else{
                sum2 += nums[i];
            }
        }
        if(sum1 == sum2){
            return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3232_FindIfDigitGameCanBeWon_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3232_find_if_digit_game_can_be_won/java/Solution3232_FindIfDigitGameCanBeWon_Approach1Test.java)
- [`Solution3232_FindIfDigitGameCanBeWon_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3232_find_if_digit_game_can_be_won/java/Solution3232_FindIfDigitGameCanBeWon_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
