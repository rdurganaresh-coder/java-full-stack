<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2601 — Prime Subtraction Operation

### *Binary Search · Array, Math, Binary Search, Greedy, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2601** | 🟡 Medium | Array, Math, Binary Search, Greedy, Number Theory | [`Solution2601_PrimeSubtractionOperation_Approach1.java`](./Solution2601_PrimeSubtractionOperation_Approach1.java) · [`Solution2601_PrimeSubtractionOperation_Approach2.java`](./Solution2601_PrimeSubtractionOperation_Approach2.java) · [`Solution2601_PrimeSubtractionOperation_Approach3.java`](./Solution2601_PrimeSubtractionOperation_Approach3.java) | [Open Problem](https://leetcode.com/problems/prime-subtraction-operation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`.

You can perform the following operation as many times as you want:

  * Pick an index `i` that you haven’t picked before, and pick a prime `p` **strictly less than** `nums[i]`, then subtract `p` from `nums[i]`.



Return _true if you can make`nums` a strictly increasing array using the above operation and false otherwise._

A **strictly increasing array** is an array whose each element is strictly greater than its preceding element.

**Example 1:**
    
    
    **Input:** nums = [4,9,6,10]
    **Output:** true
    **Explanation:** In the first operation: Pick i = 0 and p = 3, and then subtract 3 from nums[0], so that nums becomes [1,9,6,10].
    In the second operation: i = 1, p = 7, subtract 7 from nums[1], so nums becomes equal to [1,2,6,10].
    After the second operation, nums is sorted in strictly increasing order, so the answer is true.

**Example 2:**
    
    
    **Input:** nums = [6,8,11,12]
    **Output:** true
    **Explanation:** Initially nums is sorted in strictly increasing order, so we don't need to make any operations.

**Example 3:**
    
    
    **Input:** nums = [5,8,3]
    **Output:** false
    **Explanation:** It can be proven that there is no way to perform operations to make nums sorted in strictly increasing order, so the answer is false.

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * `nums.length == n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2601_PrimeSubtractionOperation_Approach1.java`](./Solution2601_PrimeSubtractionOperation_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video (simmilar code, best explaining)**

**1 Greedy Sieve of Eratosthenes (Python 98%, rest 100%)**

- Complexy: Time O(n * log(log(n))) Space O(n)

**2 Pre-Prime List (All Beats 100% Oms)**

- Complexy: Time O(n * log p) & Space O(1)

**Sieve of Atkin (Beats 100%, 0ms, 23MB [[test]](https://leetcode.com/problems/prime-subtraction-operation/submissions/1449266115))**

- Complexy: Time (O(n/log log n) & Space O(n)

**Explanation**

---
watch video first

1. Prime Number Generation:
- Uses the [Sieve of Eratosthenes ](https://en.wikipedia.org/wiki/Sieve_of_Eratosthenes) algorithm to generate prime numbers up to the maximum element in the input array
- alternative is [Sieve of Atkin](https://en.wikipedia.org/wiki/Sieve_of_Atkin) or just list of [Prime Numbers](https://en.wikipedia.org/wiki/List_of_prime_numbers) (probably won\'t pass the interview) but probably won\'t require you to memorize Sieve, idk.
- List of Prime numbers 1-1024 if you dont like Eratosthenes and AOL Atkin :

- Creates a boolean array `sieve` where **True** indicates prime numbers
- Efficiently marks non-prime numbers as False

2. Array Transformation Check:
- Iterates through the array while maintaining a `currValue` that represents the minimum required value for strict increase
- For each number, calculates the difference between current number and required value
- Makes decisions based on the difference:
    - If difference < 0: Returns **False** as we can\'t make it increasing
    - If difference is prime or 0: Moves to next number
    - If difference is not prime: Increases required value and tries again

Done.

---

**Most common Array Interview Problems**

List based on my research (interviews, reddit, github) Probably not 100% accurate but very close to my recruitments. Leetcode Premium is probably more accurate [I don\'t have]

**Easy:** [[1. Two Sum]](https://leetcode.com/problems/two-sum/solutions/5999466/beats-100-explained-step-by-step-list-most-common-array-inverview) **(common warm-up)** [[121. Best Time to Buy and Sell Stock]](https://leetcode.com/discuss/topic/6027720/solution/) [[88. Merge Sorted Array]](https://leetcode.com/problems/merge-sorted-array/solutions/6031394/beats-100-explained-step-by-step-list-most-common-string-interview-problems) [[27. Remove Element]](https://leetcode.com/problems/remove-element/solutions/6031528/beats-100-explained-step-by-step-list-most-common-array-interview-problems) [[929. Unique Email Addresses]](https://leetcode.com/problems/unique-email-addresses/solutions/6031687/explained-step-by-step-video-list-most-common-array-interview-problems)

**Medium/Hard:** [[15. 3Sum]](https://leetcode.com/problems/3sum/description/) [[42. Trapping Rain Water]](https://leetcode.com/problems/trapping-rain-water/?envType=problem-list-v2&envId=atbyk0mj) [[56. Merge Intervals]](https://leetcode.com/problems/merge-intervals/description/) [[57. Insert Interval]](https://leetcode.com/problems/insert-interval/description/) [[46. Permutations]](https://leetcode.com/problems/permutations/description/) [[53. Maximum Subarray]](https://leetcode.com/problems/maximum-subarray/description/) [[73. Set Matrix Zeroes]](https://leetcode.com/problems/set-matrix-zeroes/description/) [[284. Peeking Iterator]](https://leetcode.com/problems/peeking-iterator/description/)

**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

**[List of problems with sieve method by An-Wen Deng](https://leetcode.com/problem-list/ouv5dkh1/)**

_Explanation source: [original post](https://leetcode.com/problems/prime-subtraction-operation/solutions/6031906/)_

```java
import java.util.*;

public class Solution2601_PrimeSubtractionOperation_Approach1 {

    public boolean checkPrime(int x) {
        for (int i = 2; i <= Math.sqrt(x); i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean primeSubOperation(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int bound;
            // In case of first index, we need to find the largest prime less than nums[0].
            if (i == 0) {
                bound = nums[0];
            } else {
                // Otherwise, we need to find the largest prime, that makes the current element closest to the previous element.
                bound = nums[i] - nums[i - 1];
            }

            // If the bound is less than or equal to 0, then the array cannot be made strictly increasing.
            if (bound <= 0) {
                return false;
            }

            // Find the largest prime less than bound.
            int largestPrime = 0;
            for (int j = bound - 1; j >= 2; j--) {
                if (checkPrime(j)) {
                    largestPrime = j;
                    break;
                }
            }

            // Subtract this value from nums[i].
            nums[i] = nums[i] - largestPrime;
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2601_PrimeSubtractionOperation_Approach2.java`](./Solution2601_PrimeSubtractionOperation_Approach2.java)

```java
import java.util.*;

public class Solution2601_PrimeSubtractionOperation_Approach2 {

    public boolean isPrime(int n) {
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean primeSubOperation(int[] nums) {
        int maxElement = Integer.MIN_VALUE;
        for (int num : nums) {
            maxElement = Math.max(maxElement, num);
        }

        // Store the previousPrime array.
        int[] previousPrime = new int[maxElement + 1];
        for (int i = 2; i <= maxElement; i++) {
            if (isPrime(i)) {
                previousPrime[i] = i;
            } else {
                previousPrime[i] = previousPrime[i - 1];
            }
        }

        for (int i = 0; i < nums.length; i++) {
            int bound;
            // In case of first index, we need to find the largest prime less
            // than nums[0].
            if (i == 0) {
                bound = nums[0];
            } else {
                // Otherwise, we need to find the largest prime, that makes the
                // current element closest to the previous element.
                bound = nums[i] - nums[i - 1];
            }

            // If the bound is less than or equal to 0, then the array cannot be
            // made strictly increasing.
            if (bound <= 0) {
                return false;
            }

            // Find the largest prime less than bound.
            int largestPrime = previousPrime[bound - 1];

            // Subtract this value from nums[i].
            nums[i] -= largestPrime;
        }
        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2601_PrimeSubtractionOperation_Approach3.java`](./Solution2601_PrimeSubtractionOperation_Approach3.java)

```java
import java.util.*;

public class Solution2601_PrimeSubtractionOperation_Approach3 {

    public boolean primeSubOperation(int[] nums) {
        int maxElement = getMaxElement(nums);

        // Store the sieve array.
        boolean[] sieve = new boolean[maxElement + 1];
        fill(sieve, true);
        sieve[1] = false;
        for (int i = 2; i <= Math.sqrt(maxElement + 1); i++) {
            if (sieve[i]) {
                for (int j = i * i; j <= maxElement; j += i) {
                    sieve[j] = false;
                }
            }
        }

        // Start by storing the currValue as 1, and the initial index as 0.
        int currValue = 1;
        int i = 0;
        while (i < nums.length) {
            // Store the difference needed to make nums[i] equal to currValue.
            int difference = nums[i] - currValue;

            // If difference is less than 0, then nums[i] is already less than
            // currValue. Return false in this case.
            if (difference < 0) {
                return false;
            }

            // If the difference is prime or zero, then nums[i] can be made
            // equal to currValue.
            if (sieve[difference] == true || difference == 0) {
                i++;
                currValue++;
            } else {
                // Otherwise, try for the next currValue.
                currValue++;
            }
        }
        return true;
    }

    private int getMaxElement(int[] nums) {
        int max = -1;
        for (int num : nums) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    private void fill(boolean[] arr, boolean value) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = value;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2601_PrimeSubtractionOperation_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2601_prime_subtraction_operation/java/Solution2601_PrimeSubtractionOperation_Approach1Test.java)
- [`Solution2601_PrimeSubtractionOperation_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2601_prime_subtraction_operation/java/Solution2601_PrimeSubtractionOperation_Approach2Test.java)
- [`Solution2601_PrimeSubtractionOperation_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2601_prime_subtraction_operation/java/Solution2601_PrimeSubtractionOperation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
