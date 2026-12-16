<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1390 — Four Divisors

### *Bit Manipulation & Math · Array, Math, Prime Factorization, Sieve Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1390** | 🟡 Medium | Array, Math, Prime Factorization, Sieve Theory | [`Solution1390_FourDivisors_Approach1.java`](./Solution1390_FourDivisors_Approach1.java) · [`Solution1390_FourDivisors_Approach2.java`](./Solution1390_FourDivisors_Approach2.java) · [`Solution1390_FourDivisors_Approach3.java`](./Solution1390_FourDivisors_Approach3.java) | [Open Problem](https://leetcode.com/problems/four-divisors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the sum of divisors of the integers in that array that have exactly four divisors_. If there is no such integer in the array, return `0`.

**Example 1:**
    
    
    **Input:** nums = [21,4,7]
    **Output:** 32
    **Explanation:** 
    21 has 4 divisors: 1, 3, 7, 21
    4 has 3 divisors: 1, 2, 4
    7 has 2 divisors: 1, 7
    The answer is the sum of divisors of 21 only.
    

**Example 2:**
    
    
    **Input:** nums = [21,21]
    **Output:** 64
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1390_FourDivisors_Approach1.java`](./Solution1390_FourDivisors_Approach1.java)

```java
import java.util.*;

public class Solution1390_FourDivisors_Approach1 {

    public int sumFourDivisors(int[] nums) {
        int ans = 0;
        for (int num : nums) {
            // factorCnt: number of factors
            // factorSum: sum of factors
            int factorCnt = 0;
            int factorSum = 0;
            for (int i = 1; i * i <= num; ++i) {
                if (num % i == 0) {
                    ++factorCnt;
                    factorSum += i;
                    // check if i and num/i are equal; 
                    // if not, consider num/i as a new factor.
                    if (i * i != num) { 
                        ++factorCnt;
                        factorSum += num / i;
                    }
                }
            }
            if (factorCnt == 4) {
                ans += factorSum;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1390_FourDivisors_Approach2.java`](./Solution1390_FourDivisors_Approach2.java)

```java
import java.util.*;

public class Solution1390_FourDivisors_Approach2 {

    public int sumFourDivisors(int[] nums) {
        // C is the upper bound of the array nums, and C3 is the cube root of C.
        int C = 100000;
        int C3 = 46;

        boolean[] isPrime = new boolean[C + 1];
        Arrays.fill(isPrime, true);
        List<Integer> primes = new ArrayList<Integer>();

        // Sieve of Eratosthenes
        for (int i = 2; i <= C; ++i) {
            if (isPrime[i]) {
                primes.add(i);
            }
            for (int j = i + i; j <= C; j += i) {
                isPrime[j] = false;
            }
        }

        // Sieve of Euler
        /*
        for (int i = 2; i <= C; ++i) {
            if (isPrime[i]) {
                primes.add(i);
            }
            for (int prime : primes) {
                if (i * prime > C) {
                    break;
                }
                isPrime[i * prime] = false;
                if (i % prime == 0) {
                    break;
                }
            }
        }
        */

        // Construct all four factors using the prime table
        Map<Integer, Integer> factor4 = new HashMap<Integer, Integer>();
        for (int prime : primes) {
            if (prime <= C3) {
                factor4.put(
                    prime * prime * prime,
                    1 + prime + prime * prime + prime * prime * prime
                );
            }
        }
        for (int i = 0; i < primes.size(); ++i) {
            for (int j = i + 1; j < primes.size(); ++j) {
                if (primes.get(i) <= C / primes.get(j)) {
                    factor4.put(
                        primes.get(i) * primes.get(j),
                        1 +
                        primes.get(i) +
                        primes.get(j) +
                        primes.get(i) * primes.get(j)
                    );
                } else {
                    break;
                }
            }
        }

        int ans = 0;
        for (int num : nums) {
            if (factor4.containsKey(num)) {
                ans += factor4.get(num);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: From Brute Force to Optimal 🚀 | 4 Approaches Explained | Math + √N Optimization — [`Solution1390_FourDivisors_Approach3.java`](./Solution1390_FourDivisors_Approach3.java)

#### 📝 Explanation

**Problem in simple words**

You are given:

* An array of integers `nums`
* Example: `[21, 4, 7]`

You are asked to:

1. Look at **each number** in the array.
2. Check if it has **exactly 4 positive divisors**.
3. If it does, **add up all its divisors** and include it in a sum.
4. Return the **total sum** for all numbers in the array.

---

**What is a divisor?**

A number `d` is a **divisor of `x`** if `x % d == 0`.

Example:

---

**What does “exactly four divisors” mean?**

* Count all **positive divisors**.
* If a number has **exactly 4**, we include its sum.

Example:

| Number | Divisors    | Count | Include? |
| ------ | ----------- | ----- | -------- |
| 21     | 1, 3, 7, 21 | 4     | ✅ yes    |
| 4      | 1, 2, 4     | 3     | ❌ no     |
| 7      | 1, 7        | 2     | ❌ no     |

So for `[21, 4, 7]` → **sum of divisors of 21** = `1+3+7+21 = 32`.

---

**Patterns for exactly four divisors**

After thinking carefully, **only two types of numbers can have exactly 4 divisors**:

**Type 1: `p³`**

* Cube of a prime number
* Divisors: `1, p, p², p³`
* Example: `8 = 2³` → divisors = `1,2,4,8`

**Type 2: `p × q`**

* Product of **two distinct primes**
* Divisors: `1, p, q, p×q`
* Example: `21 = 3×7` → divisors = `1,3,7,21`

No other numbers can have **exactly 4 divisors**.

---

**How to solve the problem**

**Step-by-step**:

1. For each number `x` in the array:

   * Check if it’s a **cube of a prime** (`p³`)
   * OR check if it’s a **product of two distinct primes** (`p × q`)

2. If yes:

   * Compute the sum of its divisors
   * Add to the total sum

3. Return the total sum.

---

**Example walkthrough**

Input:

Check each number:

1. `21 = 3 × 7` → exactly 4 divisors → sum = 1+3+7+21 = 32
2. `4 = 2²` → only 3 divisors → skip
3. `7 = 7` → only 2 divisors → skip

**Output = 32**

---

**TL;DR**

* Look at numbers with exactly 4 divisors only
* They are either `p³` or `p×q`
* Sum **all divisors** of these numbers
* Return total sum

---
**Solution**

**🔴 Pure Brute Force Idea**

For **each number** in `nums`:

1. Try **every number from `1` to `x`**
2. Check if it divides `x`
3. Count divisors and sum them
4. If divisor count is exactly `4`, add the sum to the answer

---

---

**🔴 Why this is “most brute force”**

* Checks **every possible divisor**
* No early stopping
* No `sqrt(x)`
* No prime checks
* No math patterns
* Time complexity: **O(n × x)**

This is the **baseline naive solution**.

---

**🔴 Example Dry Run**

For `x = 21`:

Divisors found:

Count = 4
Sum = 32

---

**⚠️ Warning (Important)**

This solution:

* ❌ Will **TLE** for large inputs
* ❌ Not acceptable in interviews
* ❌ Only for learning / understanding

---

**🧠 Learning Path (recommended order)**

1️⃣ **Pure brute force** ← you are here
2️⃣ Brute force with `sqrt(x)`
3️⃣ Math-based (`p³`, `p×q`)
4️⃣ Sieve optimization

---

**Final one-line answer**

> This is the **most brute-force solution** because it checks every number from `1` to `x` as a divisor without any optimization.

---

**Brute Force with √x**

Observation:

> Divisors come in **pairs**: `(i, x/i)`.

So instead of checking all numbers from `1` to `x`, we can check **1 to √x**.

* If `i` divides `x`, then `j = x/i` is also a divisor.
* If `i == j` (perfect square), count it **only once**.
* Stop early if divisor count > 4 (no need to check more).

---

**Optimized Brute Force C++ Code**

---

**Why is this better?**

| Feature                    | Previous      | Now                      |
| -------------------------- | ------------- | ------------------------ |
| Divisor check              | 1 → x         | 1 → √x                   |
| Early exit if > 4 divisors | ❌             | ✔️                       |
| Perfect squares handling   | ❌             | ✔️ (i == j counted once) |
| Time complexity            | O(n × max(x)) | O(n × √max(x))           |

Example:

* x = 100000
* Previous: check 1 → 100000 (100k iterations)
* Now: check 1 → 316 (√100000 ≈ 316) ✅ huge improvement

---

**Step-by-Step Example**

Take `x = 21`:

* i = 1 → j = 21 → count = 2 → sum = 22
* i = 2 → 21 % 2 ≠ 0 → skip
* i = 3 → j = 7 → count += 2 → sum = 32
* i = 4 → 4*4 > 21 → stop

✅ Works perfectly.

---

> This is **still “brute-force”**, but now fast enough for large inputs and easy to implement.

---

**Key Insight (Number Theory)**

A number has **exactly 4 divisors** **iff** it is:

**Case 1: `p³`**

* Cube of a prime number
* Divisors → `1, p, p², p³`

**Case 2: `p × q`**

* Product of **two distinct primes**
* Divisors → `1, p, q, p×q`

> No other number can have exactly 4 divisors.

This is **the mathematical shortcut** — no divisor loops needed for most numbers.

---

**How to implement**

**Step 1: Handle `p³`**

* Find the cube root of `x` → `p = round(cbrt(x))`
* Check `p * p * p == x` and `p` is prime
* If yes, sum = `1 + p + p² + p³`

**Step 2: Handle `p × q`**

* Find **the smallest factor i** of `x` (i ≥ 2)
* Let `j = x / i`
* Check if `i` and `j` are **distinct primes**
* If yes, sum = `1 + i + j + x`

---

**Optimal C++ Code**

---

**Why this is optimal**

| Approach                 | Complexity   | Notes                                 |
| ------------------------ | ------------ | ------------------------------------- |
| Brute force              | O(n × x)     | TLE for large inputs                  |
| Brute force √x           | O(n × √x)    | Faster, still loops a lot             |
| **Number-theory (this)** | O(n × √p)    | Only check first factor + prime check |
| Fastest possible         | O(n × log x) | With sieve, optional                  |

* We **don’t check all divisors**
* We **only check the first factor** for `p×q`
* We **directly check `p³`** using cube root

✅ Perfect for interviews and contests.

---

**Key Idea for Full Optimization**

From number theory:

* A number has exactly 4 divisors if and only if it is:

1. `p³` → cube of a prime
2. `p × q` → product of **two distinct primes**

The **slow part** in previous solutions:

* Checking if a number is prime (`isPrime`) repeatedly.
* Using loops like `i * i <= x`.

We can remove that by **precomputing primes using the Sieve of Eratosthenes**.

---

**Precompute Primes with Sieve**

* Generate all primes up to `max(nums)` or `sqrt(max(nums))`.
* Prime check becomes **O(1)** using a boolean array.

---

**Optimized Steps**

1. Precompute all primes ≤ 100,000 using sieve (or up to √100,000).
2. For each number `x` in `nums`:

   * Case `p³`:

     * Compute `p = round(cbrt(x))`
     * If `p³ == x` and `p` is prime → sum divisors
   * Case `p × q`:

     * Loop i = 2 → √x (or iterate through precomputed primes ≤ √x)
     * If `x % i == 0` and `j = x / i` is prime and `i != j` → sum divisors

---

**Fully Optimized C++ Code**

---

**✅ Why this is fully optimized**

| Feature                             | Complexity                                        |
| ----------------------------------- | ------------------------------------------------- |
| Precompute primes (sieve)           | O(N log log N)                                    |
| Check cube root (`p³`)              | O(1) per number                                   |
| Check product of two primes (`p×q`) | O(√x) per number, fast because primes precomputed |
| Overall                             | O(N + sum √nums[i])                               |

* **No repeated isPrime loops**
* **No unnecessary divisor counting**
* Works for **large arrays** with numbers up to 10⁵

---

This is the **best you can do without doing advanced factorization**.

---
**Some Interview Questions**

**🔹 Easy (Concept & Brute Force)**

1. **How do you find all divisors of a number?**

   * Follow-up: Can you do it in `O(√n)`?

2. **Which numbers have exactly 2 divisors?**

   * (Answer: primes)

3. **Which numbers have exactly 3 divisors?**

   * (Perfect squares of primes)

4. **Write a function to count divisors of a number.**

5. **What is the time complexity of checking divisors from `1` to `n`?
   How can you optimize it?**

---

**🔹 Medium (Patterns & Optimization)**

6. **Which numbers have exactly 4 divisors? Explain why.** ⭐
   *(This is exactly your problem)*

7. **Given an array, return the sum of divisors of numbers having exactly 4 divisors.**

8. **How would you optimize divisor counting for multiple numbers?**

9. **What is the difference between checking till `n` vs `√n`?**

10. **Why do divisors come in pairs?**

---

**🔹 Prime Factorization Based**

11. **How many divisors does a number have if its prime factorization is:
    `n = p¹ × q² × r³`?**

12. **Given a number, determine if it is a product of exactly two primes.**

13. **Check whether a number is a cube of a prime.**

14. **Why can a perfect square never have exactly 4 divisors?** ⭐

---

**🔹 Follow-ups on Your Code**

15. **Why do we break when divisor count exceeds 4?**

16. **Why do we use `i * i <= n` instead of `i <= n`?**

17. **What happens if `i == n / i`? How do you handle it?**

18. **Why is `1` always a divisor?**

---

**🔹 Advanced / Optimization**

19. **How would you optimize this problem using a sieve?**

20. **What is the space–time tradeoff of using a sieve?**

21. **Can you solve this problem without checking all divisors?** ⭐

22. **How would your solution change if numbers go up to `10^9`?**

---

**🔹 Tricky Edge Cases**

23. **What is the number of divisors of 1?**

24. **Does 16 have exactly 4 divisors? Why or why not?**

25. **What happens if the array contains duplicate values?**

---

**🔹 System Design / Thinking**

26. **If this function is called millions of times, how would you cache results?**

27. **Can you preprocess data to answer divisor queries faster?**

---

**🔥 Most Important Interview Question (MEMORIZE)**

> **Why do only `p³` and `p × q` (distinct primes) have exactly 4 divisors?**

_Explanation source: [original post](https://leetcode.com/problems/four-divisors/solutions/7464417/)_

```java
import java.util.*;

public class Solution1390_FourDivisors_Approach3 {
    public int sumFourDivisors(int[] nums) {
        // Stores final sum of all valid numbers
        int total = 0;

        // Loop through each number in the array
        for (int x : nums) {
            int cnt = 0;  // number of divisors
            int sum = 0;  // sum of divisors

            // Try all numbers from 1 to x
            for (int d = 1; d <= x; d++) {
                // If d divides x, it's a divisor
                if (x % d == 0) {
                    cnt++;     // increment divisor count
                    sum += d;  // add divisor
                }
            }

            // Add sum only if exactly 4 divisors exist
            if (cnt == 4) total += sum;
        }

        // Return the final result
        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1390_FourDivisors_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1390_four_divisors/java/Solution1390_FourDivisors_Approach1Test.java)
- [`Solution1390_FourDivisors_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1390_four_divisors/java/Solution1390_FourDivisors_Approach2Test.java)
- [`Solution1390_FourDivisors_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1390_four_divisors/java/Solution1390_FourDivisors_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
