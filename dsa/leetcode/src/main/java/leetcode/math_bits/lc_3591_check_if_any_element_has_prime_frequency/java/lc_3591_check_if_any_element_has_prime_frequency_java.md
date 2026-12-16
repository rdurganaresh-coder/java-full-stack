<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3591 — Check if Any Element Has Prime Frequency

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3591** | 🟢 Easy | Array, Hash Table, Math, Counting, Number Theory | [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1.java`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1.java) · [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2.java`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2.java) · [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3.java`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-any-element-has-prime-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Return `true` if the frequency of any element of the array is **prime** , otherwise, return `false`.

The **frequency** of an element `x` is the number of times it occurs in the array.

A prime number is a natural number greater than 1 with only two factors, 1 and itself.

**Example 1:**

**Input:** nums = [1,2,3,4,5,4]

**Output:** true

**Explanation:**

4 has a frequency of two, which is a prime number.

**Example 2:**

**Input:** nums = [1,2,3,4,5]

**Output:** false

**Explanation:**

All elements have a frequency of one.

**Example 3:**

**Input:** nums = [2,2,2,4,4]

**Output:** true

**Explanation:**

Both 2 and 4 have a prime frequency.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Easy and Concise (2,3,5,7) — [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1.java`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1.java)

#### 📝 Explanation

**Intuition**

Check a number < 100 is a prime, just need to check 2,3,5,7。

**Explanation**

1. Count Frequencies
2. Check Each count
- If count is 2, 3, 5, or 7, it immediately returns true.
- If count is 1, or divisible by 2, 3, 5, or 7, it moves to the next frequency.
- If count is greater than 1, and it wasn't one of the small primes, and it's not divisible by any of them, it returns true.
3. No Match: If no frequency satisfies the condition, it returns false.

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/check-if-any-element-has-prime-frequency/solutions/6871930/)_

```java
import java.util.*;

public class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1 {
    public boolean checkPrimeFrequency(int[] nums) {
            Map<Integer, Integer> counts = new HashMap<>();
            for (int num : nums) {
                counts.put(num, counts.getOrDefault(num, 0) + 1);
            }
    
            for (int count : counts.values()) {
                if (count == 2 || count == 3 || count == 5 || count == 7) {
                    return true;
                }
                if (count == 1 || count % 2 == 0 || count % 3 == 0 || count % 5 == 0 || count % 7 == 0) {
                    continue;
                }
                return true;
            }
            return false;
        }
}
```

### 💡 Approach 2: 0ms | beats 100% users | Easy, Simple & Elegant — [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2.java`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem is asking us to check whether **any frequency of elements in the array is a prime number**.
My first thought is:

1. Count how many times each element appears.
2. Check whether any of those frequencies is a prime.

---

**Approach**

1. Create a frequency array (or HashMap) to store the count of each number.

   * Since the constraint is small (values `0–100`), we can use a fixed-size array of size `101`.
2. Iterate over all frequencies.
3. For each frequency, check if it is a prime number using a helper function (`checkPrime`).

   * A number is prime if it’s greater than 1 and has no divisors up to its square root.
4. If any frequency is prime → return `true`. Otherwise, return `false`.

---

**Complexity**

* **Time Complexity:**

  * Counting frequencies: **O(n)**, where `n` = size of `nums`.
  * Checking primality for each frequency (max 101 checks): **O(√m)**, where `m` = max frequency.
  * Overall: **O(n + 101√m)** ≈ **O(n + √m)**.
* **Space Complexity:**

  * Frequency array of fixed size 101 → **O(1)**.

---

_Explanation source: [original post](https://leetcode.com/problems/check-if-any-element-has-prime-frequency/solutions/7227523/)_

```java
import java.util.*;

public class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2 {
    private boolean checkPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public boolean checkPrimeFrequency(int[] nums) {
        int[] storage = new int[101];
        for (int num : nums) {
            storage[num]++;
        }
        for (int freq : storage) {
            if (checkPrime(freq)) return true;
        }
        return false;
    }
}
```

### 💡 Approach 3: Contest Solution || Beginner Friendly || HashMap || Prime Number — [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3.java`](./Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3.java)

#### 📝 Explanation

**✅ Problem Description**

You're given an array of integers. You need to check if the frequency of any number is a prime number.

For example:
In the array `[2, 3, 2, 3, 5, 5, 5, 5]`,

- 2 appears 2 times

- 3 appears 2 times

- 5 appears 4 times

Now check if any of these frequencies (2, 2, 4) are prime numbers. Since 2 is prime, the result is `true`.

**🧠 Intuition**

My first thought was:

Count how many times each number appears in the array.

Then check if any of those counts is a prime number.

**🔍 Approach**

Use a `HashMap` to store the frequency of each number.

Loop through the frequency values.

For each frequency, check if it is a prime number using a helper method.

If at least one frequency is prime, return `true`. Otherwise, return `false`.

**⏱️ Complexity**

**Time Complexity:**

- Counting frequency: O(n)

- Checking all frequencies: O(√k) for each value k

- In total: O(n + m√k) (where m is number of unique elements)

**Space Complexity:**

- HashMap to store frequency: O(n) in the worst case (if all elements are unique)

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/check-if-any-element-has-prime-frequency/solutions/6871716/)_

```java
import java.util.*;

public class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3 {
    public boolean checkPrimeFrequency(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int val : freq.values()) {
            if (isPrime(val)) {
                return true;
            }
        }
        return false;
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num == 2 || num == 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;

        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3591_check_if_any_element_has_prime_frequency/java/Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1Test.java)
- [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3591_check_if_any_element_has_prime_frequency/java/Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2Test.java)
- [`Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3591_check_if_any_element_has_prime_frequency/java/Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
