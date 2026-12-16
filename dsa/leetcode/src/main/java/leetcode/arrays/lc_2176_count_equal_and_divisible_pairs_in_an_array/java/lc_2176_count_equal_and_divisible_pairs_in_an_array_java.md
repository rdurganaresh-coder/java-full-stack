<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2176 — Count Equal and Divisible Pairs in an Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2176** | 🟢 Easy | Array | [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1.java`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1.java) · [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2.java`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2.java) · [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3.java`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of length `n` and an integer `k`, return _the**number of pairs**_ `(i, j)` _where_ `0 <= i < j < n`, _such that_ `nums[i] == nums[j]` _and_ `(i * j)` _is divisible by_ `k`. 

**Example 1:**
    
    
    **Input:** nums = [3,1,2,2,2,1,3], k = 2
    **Output:** 4
    **Explanation:**
    There are 4 pairs that meet all the requirements:
    - nums[0] == nums[6], and 0 * 6 == 0, which is divisible by 2.
    - nums[2] == nums[3], and 2 * 3 == 6, which is divisible by 2.
    - nums[2] == nums[4], and 2 * 4 == 8, which is divisible by 2.
    - nums[3] == nums[4], and 3 * 4 == 12, which is divisible by 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], k = 1
    **Output:** 0
    **Explanation:** Since no value in nums is repeated, there are no pairs (i,j) that meet all the requirements.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i], k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1.java`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1.java)

```java
import java.util.*;

public class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1 {

    public int countPairs(int[] nums, int k) {
        int n = nums.length;
        int res = 0; // number of pairs meeting the requirements
        for (int i = 0; i < n - 1; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if ((i * j) % k == 0 && nums[i] == nums[j]) {
                    ++res;
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: O(n²) ➜ O(n*√k) ➜ O(n log n) |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2.java`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an array `nums` and we need to find the number of **pairs of elements** in `nums` which satisfies both the conditions :
    - `nums[i] == nums[j]`
    - $$i * j \ == \ k$$
    - Where `0 <= i < j < n`
- **For example :** if `nums = [5, 1, 1, 3]` and `k = 2`
    - Here the pair `(1, 1)` at indexes `(1,2)` is **valid** as
    - `nums[i] == nums[j] == 1`
    - `(i * j) % k == 0` or `(2 * 1) % 2 == 0`.
---
**💡 Approach 1 → Using Two Pointers**

- This is the brute force approach where we simply traverse over the array with two pointers `i` and `j` and check for the indexes where the condition given in the problem is `true`.
- **🕒 Time Complexity →** $$O(n^2)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🛠️ Brute Force Implementation**

---
**✨ Approach 2 → Using Map & GCD**

- In this approach we basically pre-compute the divisors of `k` so that we can use `gcd` later to find the pairs which are divisible by `k`.

**1️⃣ Step 1 → Storing `[element, indexes]` in map**

- We declare an unordered map to store the `[number, indexes at which its present]` for all the elements in `nums`.
---
**2️⃣ Step 2 → Pre-computing divisors of k**

- We then pre-compute all the divisors of `k` in $$O(n \cdot \sqrt{k})$$ time by traversing from `1` to $$(\sqrt{k})$$ by storing both, the **divisor** and **dividend** each time we find `d % k == 0`.
---
**3️⃣ Step 3 → Counting valid pairs using GCD**

`
- We now traverse through the map we initialized earlier.
- As we have stored the `[number, indexes at which its present]` in the map therefore we do not need to check for the condition `nums[i] == nums[j]` as all numbers with same value are stored along with their indexes in the map.
- **For example :** for `nums = [1, 3, 5, 1]`, in the map `mpp[1] = [0, 3]`, so as `mpp[1]` stores **indexes of elements** having value `1`, therefore we **do not** need to check for `nums[i] == nums[j]`.
- This means that we have already grouped equal values, so `vec` holds all indices for one value—no need to check `nums[i] == nums[j]` here as they are present under the **same key**.
- For each index `i` in `vec`:
  1. Compute `gcdd = gcd(i, k)`.
     - `gcdd` are the factors of `k` contributed by `i`.
  2. Let `need = k / gcdd`.
     - Any earlier index `j` with `j % need == 0` makes `(i * j)` divisible by `k`.
  3. `pairs += mpp[need]`
     - `mpp[need]` is how many earlier `j` were multiples of `need`.
  4. Update `mpp`: for each `d` in `divisors`, if `i % d == 0` then `mpp[d]++`.
     - Now future indices can count this `i` when they need divisor `d`.
- This lets us count each valid `(i, j)` in $$O(1)$$ per index, for an overall $$O(n \cdot \sqrt{k})$$ time for the whole array.
- **🕒 Time Complexity →** $$O(n \cdot \sqrt{k})$$
- **💾 Space Complexity →** $$O(n)$$
---
**🚶‍♂️Example Walkthrough**

- For `nums = [3, 1, 2, 2, 2, 1, 3]` and `k = 2`:
  - **Precompute divisors** of `k = 2` →

  - **Build** `mpp` mapping each value to its indices →
    | Value | Indices     |
    |:-----:|:-----------:|
    | 3     | [0, 6]      |
    | 1     | [1, 5]      |
    | 2     | [2, 3, 4]   |
  - **Process** each group with an **inner map** (`mpp2`) that tracks how many previous indices contributed each divisor.

  ---
  **Group for value 3** (`vec = [0,6]`), start with `pairs = 0`, `mpp2 = {}`:
  1. `i = 0`
     - `gcdd = gcd(0,2) = 2` → `need = 2/2 = 1`
     - `pairs += mpp2[1]` → `0 + 0 = 0`
     - **Update** `mpp2` for divisors of `0`:
       - `0 % 1 == 0` → `mpp2[1] = 1`
       - `0 % 2 == 0` → `mpp2[2] = 1`
  2. `i = 6`
     - `gcdd = gcd(6,2) = 2` → `need = 2/2 = 1`
     - `pairs += mpp2[1]` → `0 + 1 = 1`
     - **Update** `mpp2` for divisors of `6`:
       - `6 % 1 == 0` → `mpp2[1] = 2`
       - `6 % 2 == 0` → `mpp2[2] = 2`

  **After group 3 → `pairs = 1`**

  ---
  **Group for value 1** (`vec = [1,5]`), reset `mpp2 = {}`:
  1. `i = 1`
     - `gcdd = gcd(1,2) = 1` → `need = 2/1 = 2`
     - `pairs += mpp2[2]` → `1 + 0 = 1`
     - **Update** `mpp2`: `1 % 1 == 0` → `mpp2[1] = 1`
  2. `i = 5`
     - `gcdd = gcd(5,2) = 1` → `need = 2/1 = 2`
     - `pairs += mpp2[2]` → `1 + 0 = 1`
     - **Update** `mpp2`: `5 % 1 == 0` → `mpp2[1] = 2`

  **After group 1 → `pairs = 1`**

  ---
  **Group for value 2** (`vec = [2,3,4]`), reset `mpp2 = {}`:
  1. `i = 2`
     - `gcdd = gcd(2,2) = 2` → `need = 2/2 = 1`
     - `pairs += mpp2[1]` → `1 + 0 = 1`
     - **Update** `mpp2`:
       - `2 % 1 == 0` → `mpp2[1] = 1`
       - `2 % 2 == 0` → `mpp2[2] = 1`
  2. `i = 3`
     - `gcdd = gcd(3,2) = 1` → `need = 2/1 = 2`
     - `pairs += mpp2[2]` → `1 + 1 = 2`
     - **Update** `mpp2`: `3 % 1 == 0` → `mpp2[1] = 2`
  3. `i = 4`
     - `gcdd = gcd(4,2) = 2` → `need = 2/2 = 1`
     - `pairs += mpp2[1]` → `2 + 2 = 4`
     - **Update** `mpp2`:
       - `4 % 1 == 0` → `mpp2[1] = 3`
       - `4 % 2 == 0` → `mpp2[2] = 2`

  **After group 2 → `pairs = 4`**

- **Total pairs = 4**
---
**💻 Implementation**

---
**🚀 Approach 3 → Using Safe Unordered Map & GCD**

**This approach is for C++ only.**

- This is approach is the same as the Approach 2 but we use a custom hashmap / safe unordered map here.
- Basically the time taken for insertions in an unordered map **isn't always** $$O(1)$$ due to hash collisions and we can fix this using a safe unordered map.
- There is much more detail about this where how insertions in a map are stored in forms of prime but I feel it isn't right to discuss it here as it's **more of a cp style concept**.
- I'd just post the link here though for whoever is interested to go through it in depth → [Safe Unordered Map & How it Works?](https://codeforces.com/blog/entry/62393)
- Note that this would be the **optimal solution** if this question was marked as a medium or hard or the constraints wouldn't have been this low as its the optimal method to avoid hashing collisions for large testcases.
- **🕒 Time Complexity →** $$O(n \ log \ n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**⚙️ Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/solutions/6658286/)_

```java
import java.util.*;

public class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2 {
    public int countPairs(int[] nums, int k) {
        int pairs = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j] && (i * j) % k == 0) {
                    pairs++;
                }
            }
        }
        return pairs;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯%🎯 | 2 : Approach |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3.java`](./Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3.java)

#### 📝 Explanation

---

----

-----

**Approach 1**

---

**💡 Intuition**

We are given a list of integers and asked to count the number of **index pairs `(i, j)`** such that:
- `i < j`
- `nums[i] == nums[j]`
- `(i * j) % k == 0`

A brute-force approach is acceptable here since the constraint sizes are likely manageable (typically `n <= 1000`). We simply need to iterate over all valid pairs and apply the given conditions. There are no optimization tricks needed — the condition itself restricts the number of valid pairs.

---

**🛠️ Approach**

1. Loop through all possible index pairs `(i, j)` where `i < j`.
2. For each pair:
   - Check if `nums[i] == nums[j]`.
   - Check if the product `i * j` is divisible by `k`.
3. If both conditions are met, increment the count.
4. Return the total count.

This is a simple **brute-force nested loop** approach.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n^2)$$
  - Because we examine all pairs `(i, j)` such that `0 <= i < j < n`. For each such pair, we do constant time checks.
- **Space complexity:** $$O(1)$$
  - We use a fixed number of variables. No extra space is used apart from loop counters and the count variable.

---

**✅ Code Implementations**

----

-----

**Approach 2**

---

---

**💡 Intuition**

Instead of checking every possible pair in the array, we observe that the condition `nums[i] == nums[j]` significantly reduces the number of valid pairs.
So we can group all indices of equal elements together and only check index pairs within those groups for the divisibility condition `(i * j) % k == 0`.
This optimization helps reduce the number of unnecessary comparisons, especially when the list has many duplicates.

---

**🛠️ Approach**

1. **Group Indices by Value**:
   - Traverse the array and build a map where keys are the elements and values are lists of indices where that element occurs.

2. **Process Each Group**:
   - For each list of indices corresponding to the same element:
     - Iterate over all index pairs `(i, j)` such that `i < j`.
     - Check if `(i * j) % k == 0`, and if so, increment the count.

This is much faster when there are many repeating values because it skips checking across different values.

---

**⏱️ Complexity**

- **Time complexity**: $$O(n^2)$$ in the worst case, where all `n` elements are the same and we compare all pairs.
  However, in practice, the time is significantly reduced due to grouping and skipping unmatched values.

- **Space complexity**: $$O(n)$$
  - We store a map with lists of indices. In the worst case (all values unique), we store all indices.

---

**✅ Code**

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/solutions/6659008/)_

```java
import java.util.*;

public class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3 {
    public int countPairs(int[] nums, int k) {
        int count = 0;
        int n = nums.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] == nums[j] && ((long)i * j) % k == 0) {
                    count++;
                }
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2176_count_equal_and_divisible_pairs_in_an_array/java/Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1Test.java)
- [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2176_count_equal_and_divisible_pairs_in_an_array/java/Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2Test.java)
- [`Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2176_count_equal_and_divisible_pairs_in_an_array/java/Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
