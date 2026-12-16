<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3574 — Maximize Subarray GCD Score

### *Bit Manipulation & Math · Array, Math, Enumeration, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3574** | 🔴 Hard | Array, Math, Enumeration, Number Theory | [`Solution3574_MaximizeSubarrayGcdScore_Approach1.java`](./Solution3574_MaximizeSubarrayGcdScore_Approach1.java) · [`Solution3574_MaximizeSubarrayGcdScore_Approach2.java`](./Solution3574_MaximizeSubarrayGcdScore_Approach2.java) · [`Solution3574_MaximizeSubarrayGcdScore_Approach3.java`](./Solution3574_MaximizeSubarrayGcdScore_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-subarray-gcd-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of positive integers `nums` and an integer `k`.

You may perform at most `k` operations. In each operation, you can choose one element in the array and **double** its value. Each element can be doubled **at most** once.

The **score** of a contiguous **subarray** is defined as the **product** of its length and the _greatest common divisor (GCD)_ of all its elements.

Your task is to return the **maximum** **score** that can be achieved by selecting a contiguous subarray from the modified array.

**Note:**

  * The **greatest common divisor (GCD)** of an array is the largest integer that evenly divides all the array elements.



**Example 1:**

**Input:** nums = [2,4], k = 1

**Output:** 8

**Explanation:**

  * Double `nums[0]` to 4 using one operation. The modified array becomes `[4, 4]`.
  * The GCD of the subarray `[4, 4]` is 4, and the length is 2.
  * Thus, the maximum possible score is `2 × 4 = 8`.



**Example 2:**

**Input:** nums = [3,5,7], k = 2

**Output:** 14

**Explanation:**

  * Double `nums[2]` to 14 using one operation. The modified array becomes `[3, 5, 14]`.
  * The GCD of the subarray `[14]` is 14, and the length is 1.
  * Thus, the maximum possible score is `1 × 14 = 14`.



**Example 3:**

**Input:** nums = [5,5,5], k = 1

**Output:** 15

**Explanation:**

  * The subarray `[5, 5, 5]` has a GCD of 5, and its length is 3.
  * Since doubling any element doesn't improve the score, the maximum score is `3 × 5 = 15`.



**Constraints:**

  * `1 <= n == nums.length <= 1500`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Pow of 2, Time O(n^2), Space O(1) — [`Solution3574_MaximizeSubarrayGcdScore_Approach1.java`](./Solution3574_MaximizeSubarrayGcdScore_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

Doubling an element increases its value and can improve the GCD of a subarray.

We will double `A[i]` with the minimum pow of 2.

**🛠️ Explanation**

For each number `A[i]`, extract its power-of-two part `B[i] = A[i] & -A[i]`.

Brute Force All Subarrays:

For each subarray `[i, j]`, compute:

- GCD of the `A[i..j]`

- Minimum power-of-two (low bit) `min_pow = A[j] & -A[j]`

- Count how many times `min_pow` appears in the subarray

If `count ≤ k`, you can double all of them, so multiply GCD by 2.

Compute `score = GCD × (2 if count ≤ k) × length`

Update `res` with the maximum score found.

✅ Key Insight:
Doubling an element is equivalent to doubling its pow of 2 value, which influences the GCD.
So you're tracking how many elements in the subarray share the smallest pow of 2, and only try doubling those.

**⏱️ Complexity**

Time: `O(n * (n + log max(A))`. (sum here instead of production)
Space: `O(1)`, ignoring `gcd`
<br>

Python in short, very slow:

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarray-gcd-score/solutions/6820683/)_

```java
import java.util.*;

public class Solution3574_MaximizeSubarrayGcdScore_Approach1 {
    public long maxGCDScore(int[] A, int k) {
            int n = A.length, B[] = new int[n], low;
            long res = 0;
            for (int i = 0; i < n; i++) {
                int a = A[i], count = 0, minPow = Integer.MAX_VALUE;
                for (int j = i; j < n; j++) {
                    a = gcd(a, A[j]);
                    low = A[j] & -A[j];
                    if (low < minPow) {
                        minPow = low;
                        count = 0;
                    }
                    if (low == minPow) {
                        count++;
                    }
                    long cur = 1L * a * ((count <= k) ? 2 : 1) * (j - i + 1);
                    res = Math.max(res, cur);
                }
            }
            return res;
        }
    
        private int gcd(int a, int b) {
            return b == 0 ? a : gcd(b, a % b);
        }
}
```

### 💡 Approach 2: 3574. Maximize Subarray GCD Score — [`Solution3574_MaximizeSubarrayGcdScore_Approach2.java`](./Solution3574_MaximizeSubarrayGcdScore_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

Every number in the array can be uniquely represented as:

Where:

* `e` is the number of trailing zeros in `x`'s binary representation (i.e., the power of 2).
* `b` is the odd part of `x` (i.e., `x >> e`).

This representation allows us to compute the **GCD of any subarray** `[i…j]` as:

To solve the problem, we compute a score for each subarray defined by:

And if the **count of elements with the minimum exponent** in the subarray is **≤ k**, then the score is **doubled**.

So the challenge reduces to:

1. Keeping track of the minimum trailing-zero count (`e`) and how many times it appears.
2. Maintaining the rolling GCD of the odd bases (`b`) within a subarray.
3. Iterating through all subarrays to compute and track the **maximum score**.

By decoupling each number into powers of two and its odd component, we reduce the complexity of the GCD operation and make the scoring formula easier to manage.

**Approach**

<!-- Describe your approach to solving the problem. -->

To solve the problem efficiently, we follow these key steps :

**1. **Preprocessing**

For each number in the array :

* Compute the number of trailing zeros `e` using `Integer.numberOfTrailingZeros(nums[i])`.
* Compute the odd part `b` by right-shifting the number: `b = nums[i] >> e`.

This splits every number into a power-of-two and an odd component:

Store these in two arrays: `expo[]` and `base[]`.

---

**2. **Sliding Window over Subarrays**

We iterate over all possible subarrays `[start...end]`:

* **Track GCD of `base[start..end]`** using a helper `gcd` function.
* **Track the minimum exponent (`minExp`)** in the subarray, and how many times it occurs (`countMin`).

This is done with two variables updated inside the nested loop.

---

**3. **Score Calculation**

For each subarray:

1. Compute the subarray GCD as:

2. Compute the score:

3. If `countMin <= k`, **double the score** :

4. Update the `maxScore` if this score is the largest seen so far.

---

**4. **GCD Helper Function**

A helper function computes the GCD of two numbers iteratively:

---

**Complexity**

* **Time Complexity:**
  **O(n² × log V)**

  * We check all subarrays, which takes **O(n²)** time.
  * For each subarray, we compute the **GCD**, which takes **O(log V)** time where `V` is the maximum number in `nums`.

* **Space Complexity:**
  **O(n)**

  * Two additional arrays `expo[]` and `base[]` of size `n` are used for preprocessing.
  * GCD and other variables use constant space in each loop iteration.

---

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarray-gcd-score/solutions/6842588/)_

```java
import java.util.*;

public class Solution3574_MaximizeSubarrayGcdScore_Approach2 {
    public long maxGCDScore(int[] nums, int k) {
        int n = nums.length;
        int[] expo = new int[n];
        int[] base = new int[n];
        for (int i = 0; i < n; i++) {
            expo[i] = Integer.numberOfTrailingZeros(nums[i]);
            base[i] = nums[i] >> expo[i];
        }
        long ans = 0;
        for (int start = 0; start < n; start++) {
            long g = 0;
            int minExp = Integer.MAX_VALUE;
            int countMin = 0;
            for (int end = start; end < n; end++) {
                if (expo[end] < minExp) {
                    minExp = expo[end];
                    countMin = 1;
                } else if (expo[end] == minExp) {
                    countMin++;
                }
                g = gcd(g, base[end]);
                long baseGCD = g << minExp;
                long score = (end - start + 1) * baseGCD;
                if (countMin <= k) {
                    score *= 2;
                }
                if (score > ans) {
                    ans = score;
                }
            }
        }
        return ans;
    }
    
    private long gcd(long a, long b) {
        while (a != 0) {
            long t = a;
            a = b % a;
            b = t;
        }
        return b;
    }
}
```

### 💡 Approach 3: [100% Better] Java - Intuitive Explanation  — [`Solution3574_MaximizeSubarrayGcdScore_Approach3.java`](./Solution3574_MaximizeSubarrayGcdScore_Approach3.java)

#### 📝 Explanation

**Intuition**

I have a option to double any element where each element can be doubled at most 1 time.

This means I have the power to play with powerOf2 of each element. When I say powerOf2 of each element - I mean I can add another 2 to number of '2's in the prime factorization of the element.

        for 20 : 5 * 2 * 2; there are 2 twos
        for 25 : 5 * 5; there are 0 twos

so, according to question I can add another two to their prime factorization.

Now, For a subarray under consideration - I keep track of elements which has min powerOf2 and number of such elements.

Why? Because - I can add another 2 to their primefactorization - I want to track numbers which are dragging down the gcd. And I also tract how many such numbers are there. Because if count of such numbers are more than k - then there is nothing I can do to improve the gcd. However, if count of such numbers are less-than-equal to k then - I can multiply 2 to such elements or we can say add another two to their prime factorization - which will simply double the gcd.

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarray-gcd-score/solutions/6821370/)_

```java
import java.util.*;

public class Solution3574_MaximizeSubarrayGcdScore_Approach3 {
    public long maxGCDScore(int[] nums, int k) {
            int N = nums.length;
            long ans = 0l;
            int[] powerOf2 = new int[N];
            for (int i = 0; i < N; i++) {
                powerOf2[i] = nums[i] & -nums[i];
            }
            for (int i = 0; i < N; i++) {
                long gcdSoFar = nums[i];
                int minPowerOf2 = Integer.MAX_VALUE;
                int minPowerOf2Count = 0;
                for (int j = i; j < N; j++) {
                    gcdSoFar = gcd(gcdSoFar, nums[j]);
                    if (powerOf2[j] < minPowerOf2) {
                        minPowerOf2 = powerOf2[j];
                        minPowerOf2Count = 1;
                    } else if (powerOf2[j] == minPowerOf2) {
                        minPowerOf2Count++;
                    }
    
                    if (minPowerOf2Count <= k) {
                        ans = Math.max(ans, gcdSoFar * (j - i + 1) * 2l);
                    } else {
                        ans = Math.max(ans, gcdSoFar * (j - i + 1l));
                    }
                }
            }
            return ans;
        }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3574_MaximizeSubarrayGcdScore_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3574_maximize_subarray_gcd_score/java/Solution3574_MaximizeSubarrayGcdScore_Approach1Test.java)
- [`Solution3574_MaximizeSubarrayGcdScore_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3574_maximize_subarray_gcd_score/java/Solution3574_MaximizeSubarrayGcdScore_Approach2Test.java)
- [`Solution3574_MaximizeSubarrayGcdScore_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3574_maximize_subarray_gcd_score/java/Solution3574_MaximizeSubarrayGcdScore_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
