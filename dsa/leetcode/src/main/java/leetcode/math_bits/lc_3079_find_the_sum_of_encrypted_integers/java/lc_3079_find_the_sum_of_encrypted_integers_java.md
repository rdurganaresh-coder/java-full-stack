<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3079 — Find the Sum of Encrypted Integers

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3079** | 🟢 Easy | Array, Math | [`Solution3079_FindTheSumOfEncryptedIntegers_Approach1.java`](./Solution3079_FindTheSumOfEncryptedIntegers_Approach1.java) · [`Solution3079_FindTheSumOfEncryptedIntegers_Approach2.java`](./Solution3079_FindTheSumOfEncryptedIntegers_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-sum-of-encrypted-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` containing **positive** integers. We define a function `encrypt` such that `encrypt(x)` replaces **every** digit in `x` with the **largest** digit in `x`. For example, `encrypt(523) = 555` and `encrypt(213) = 333`.

Return _the**sum** of encrypted elements_.

**Example 1:**

**Input:** nums = [1,2,3]

**Output:** 6

**Explanation:** The encrypted elements are `[1,2,3]`. The sum of encrypted elements is `1 + 2 + 3 == 6`.

**Example 2:**

**Input:** nums = [10,21,31]

**Output:** 66

**Explanation:** The encrypted elements are `[11,22,33]`. The sum of encrypted elements is `11 + 22 + 33 == 66`.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: B K's Solution (East to Understand) — [`Solution3079_FindTheSumOfEncryptedIntegers_Approach1.java`](./Solution3079_FindTheSumOfEncryptedIntegers_Approach1.java)

#### 📝 Explanation

**Intuition**

The idea is to encrypt each number in an array by replacing every digit of that number with its maximum digit, and then sum up all the encrypted numbers.

For example, if the number is 539, the maximum digit is 9.
Replacing all digits with 9 gives 999.

So, the encryption of 539 → 999.
The problem simply repeats this for every number and sums them up.

**Approach**

1. Find the maximum digit in the number

    * Use modulo (% 10) to extract digits.

    * Keep track of the largest digit m.

2. Form the encrypted number

    * Once the maximum digit is known, replace each digit of the original number with m.

    * Multiply by the correct place value (1, 10, 100, …) to reconstruct the number.

3. Sum all encrypted numbers

    * For each number in the array nums, call Encrypt(num) and add the result to the total sum.

**Complexity**

- Time complexity:
**O(1)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/find-the-sum-of-encrypted-integers/solutions/7313719/)_

```java
import java.util.*;

public class Solution3079_FindTheSumOfEncryptedIntegers_Approach1 {
    private int Encrypt(int num) {
        int temp = num, m = 0;
        while(temp > 0) {
            int d = temp % 10;
            if(d > m) m = d;
            temp /= 10;
        }
        int res = 0, p = 1;
        while(num > 0) {
            res += m * p;
            p *= 10;
            num /= 10;
        }
        return res;
    }
    public int sumOfEncryptedInt(int[] nums) {
        int ans = 0;
        for(int i = 0; i < nums.length; i++) {
            ans += Encrypt(nums[i]);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Sum of Encrypted Integers | Digit Manipulation | Java — [`Solution3079_FindTheSumOfEncryptedIntegers_Approach2.java`](./Solution3079_FindTheSumOfEncryptedIntegers_Approach2.java)

#### 📝 Explanation

**Intuition**

For each number, we need to find its **maximum digit**.

Then, we replace every digit of that number with the maximum digit.

For example:

`527 → max digit = 7 → encrypted number = 777`

To do this, we first find the maximum digit and then construct the encrypted number using the same number of digits.

**Approach**

1. Traverse through every number in the array.
2. Store the original number in `ori` because we need the original number again after finding the maximum digit.
3. Find the maximum digit:

   * `i % 10` gives the last digit.
   * `i /= 10` removes the last digit.
4. Once the maximum digit is found, construct the encrypted number:

   * Use `ori % 10` to process each digit.
   * Instead of the original digit, add `max * place`.
   * Increase `place` by multiplying it by `10`.
5. Add the encrypted number to `sum`.
6. Return the total sum.

For example:

`527 → max = 7 → 777`

`10 → max = 1 → 11`

**Complexity**

* Time complexity: `O(n × d)`

  Where `n` is the number of elements and `d` is the number of digits in a number.

* Space complexity: `O(1)`

  We only use a few extra variables.

_Explanation source: [original post](https://leetcode.com/problems/find-the-sum-of-encrypted-integers/solutions/8524880/)_

```java
import java.util.*;

public class Solution3079_FindTheSumOfEncryptedIntegers_Approach2 {

    public int sumOfEncryptedInt(int[] nums) {

        int sum = 0;

        for (int i : nums) {

            int ori = i;
            int max = 0;

            // Find maximum digit
            while (i > 0) {
                int temp = i % 10;
                max = Math.max(max, temp);
                i /= 10;
            }

            // Create encrypted number
            int newnum = 0;
            int place = 1;

            while (ori > 0) {
                int digit = ori % 10;

                newnum += max * place;

                place *= 10;
                ori /= 10;
            }

            sum += newnum;
        }

        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3079_FindTheSumOfEncryptedIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3079_find_the_sum_of_encrypted_integers/java/Solution3079_FindTheSumOfEncryptedIntegers_Approach1Test.java)
- [`Solution3079_FindTheSumOfEncryptedIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3079_find_the_sum_of_encrypted_integers/java/Solution3079_FindTheSumOfEncryptedIntegers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
