<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2553 — Separate the Digits in an Array

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2553** | 🟢 Easy | Array, Simulation | [`Solution2553_SeparateTheDigitsInAnArray_Approach1.java`](./Solution2553_SeparateTheDigitsInAnArray_Approach1.java) · [`Solution2553_SeparateTheDigitsInAnArray_Approach2.java`](./Solution2553_SeparateTheDigitsInAnArray_Approach2.java) · [`Solution2553_SeparateTheDigitsInAnArray_Approach3.java`](./Solution2553_SeparateTheDigitsInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/separate-the-digits-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of positive integers `nums`, return _an array_`answer` _that consists of the digits of each integer in_`nums` _after separating them in**the same order** they appear in _`nums`.

To separate the digits of an integer is to get all the digits it has in the same order.

  * For example, for the integer `10921`, the separation of its digits is `[1,0,9,2,1]`.



**Example 1:**
    
    
    **Input:** nums = [13,25,83,77]
    **Output:** [1,3,2,5,8,3,7,7]
    **Explanation:** 
    - The separation of 13 is [1,3].
    - The separation of 25 is [2,5].
    - The separation of 83 is [8,3].
    - The separation of 77 is [7,7].
    answer = [1,3,2,5,8,3,7,7]. Note that answer contains the separations in the same order.
    

**Example 2:**
    
    
    **Input:** nums = [7,1,3,9]
    **Output:** [7,1,3,9]
    **Explanation:** The separation of each integer in nums is itself.
    answer = [7,1,3,9].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2553_SeparateTheDigitsInAnArray_Approach1.java`](./Solution2553_SeparateTheDigitsInAnArray_Approach1.java)

```java
import java.util.*;

public class Solution2553_SeparateTheDigitsInAnArray_Approach1 {

    public int[] separateDigits(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for (int x : nums) {
            List<Integer> tmp = new ArrayList<>();
            while (x > 0) {
                tmp.add(x % 10);
                x /= 10;
            }
            for (int i = tmp.size() - 1; i >= 0; i--) {
                res.add(tmp.get(i));
            }
        }

        int[] result = new int[res.size()];
        for (int i = 0; i < res.size(); i++) {
            result[i] = res.get(i);
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2553_SeparateTheDigitsInAnArray_Approach2.java`](./Solution2553_SeparateTheDigitsInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution2553_SeparateTheDigitsInAnArray_Approach2 {

    public int[] separateDigits(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for (int i = nums.length - 1; i >= 0; i--) {
            int x = nums[i];
            while (x > 0) {
                res.add(x % 10);
                x /= 10;
            }
        }

        Collections.reverse(res);
        int[] result = new int[res.size()];
        for (int i = 0; i < res.size(); i++) {
            result[i] = res.get(i);
        }
        return result;
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2553_SeparateTheDigitsInAnArray_Approach3.java`](./Solution2553_SeparateTheDigitsInAnArray_Approach3.java)

#### 📝 Explanation

---

**Approach**

I created an empty result array.

Then I looped through every number in `nums`.

For each number:

1. I converted the number into a string.
2. I looped through every character of that string.
3. I converted the character back into an integer digit.
4. I added that digit into the result array.

At the end, I returned the final array containing all separated digits.

---

_Explanation source: [original post](https://leetcode.com/problems/separate-the-digits-in-an-array/solutions/8186207/)_

```java
import java.util.*;

public class Solution2553_SeparateTheDigitsInAnArray_Approach3 {
    public int[] separateDigits(int[] nums) {
        
        List<Integer> list = new ArrayList<>();

        for (int num : nums) {

            String s = String.valueOf(num);

            for (char ch : s.toCharArray()) {

                list.add(ch - '0');
            }
        }

        int[] result = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2553_SeparateTheDigitsInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2553_separate_the_digits_in_an_array/java/Solution2553_SeparateTheDigitsInAnArray_Approach1Test.java)
- [`Solution2553_SeparateTheDigitsInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2553_separate_the_digits_in_an_array/java/Solution2553_SeparateTheDigitsInAnArray_Approach2Test.java)
- [`Solution2553_SeparateTheDigitsInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2553_separate_the_digits_in_an_array/java/Solution2553_SeparateTheDigitsInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
