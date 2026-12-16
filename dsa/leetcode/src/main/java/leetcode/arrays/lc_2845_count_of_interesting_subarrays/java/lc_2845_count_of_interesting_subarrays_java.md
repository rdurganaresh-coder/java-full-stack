<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2845 — Count of Interesting Subarrays

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2845** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution2845_CountOfInterestingSubarrays_Approach1.java`](./Solution2845_CountOfInterestingSubarrays_Approach1.java) · [`Solution2845_CountOfInterestingSubarrays_Approach2.java`](./Solution2845_CountOfInterestingSubarrays_Approach2.java) · [`Solution2845_CountOfInterestingSubarrays_Approach3.java`](./Solution2845_CountOfInterestingSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-of-interesting-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, an integer `modulo`, and an integer `k`.

Your task is to find the count of subarrays that are **interesting**.

A **subarray** `nums[l..r]` is **interesting** if the following condition holds:

  * Let `cnt` be the number of indices `i` in the range `[l, r]` such that `nums[i] % modulo == k`. Then, `cnt % modulo == k`.



Return _an integer denoting the count of interesting subarrays._

**Note:** A subarray is _a contiguous non-empty sequence of elements within an array_.

**Example 1:**
    
    
    **Input:** nums = [3,2,4], modulo = 2, k = 1
    **Output:** 3
    **Explanation:** In this example the interesting subarrays are: 
    The subarray nums[0..0] which is [3]. 
    - There is only one index, i = 0, in the range [0, 0] that satisfies nums[i] % modulo == k. 
    - Hence, cnt = 1 and cnt % modulo == k.  
    The subarray nums[0..1] which is [3,2].
    - There is only one index, i = 0, in the range [0, 1] that satisfies nums[i] % modulo == k.  
    - Hence, cnt = 1 and cnt % modulo == k.
    The subarray nums[0..2] which is [3,2,4]. 
    - There is only one index, i = 0, in the range [0, 2] that satisfies nums[i] % modulo == k. 
    - Hence, cnt = 1 and cnt % modulo == k. 
    It can be shown that there are no other interesting subarrays. So, the answer is 3.

**Example 2:**
    
    
    **Input:** nums = [3,1,9,6], modulo = 3, k = 0
    **Output:** 2
    **Explanation:** In this example the interesting subarrays are: 
    The subarray nums[0..3] which is [3,1,9,6]. 
    - There are three indices, i = 0, 2, 3, in the range [0, 3] that satisfy nums[i] % modulo == k. 
    - Hence, cnt = 3 and cnt % modulo == k. 
    The subarray nums[1..1] which is [1]. 
    - There is no index, i, in the range [1, 1] that satisfies nums[i] % modulo == k. 
    - Hence, cnt = 0 and cnt % modulo == k. 
    It can be shown that there are no other interesting subarrays. So, the answer is 2.

**Constraints:**

  * `1 <= nums.length <= 10^5 `
  * `1 <= nums[i] <= 10^9`
  * `1 <= modulo <= 10^9`
  * `0 <= k < modulo`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2845_CountOfInterestingSubarrays_Approach1.java`](./Solution2845_CountOfInterestingSubarrays_Approach1.java)

```java
import java.util.*;

public class Solution2845_CountOfInterestingSubarrays_Approach1 {

    public long countInterestingSubarrays(
        List<Integer> nums,
        int modulo,
        int k
    ) {
        int n = nums.size();
        HashMap<Integer, Integer> cnt = new HashMap<>();
        long res = 0;
        int prefix = 0;
        cnt.put(0, 1);
        for (int i = 0; i < n; i++) {
            prefix += nums.get(i) % modulo == k ? 1 : 0;
            res += cnt.getOrDefault((prefix - k + modulo) % modulo, 0);
            cnt.put(prefix % modulo, cnt.getOrDefault(prefix % modulo, 0) + 1);
        }
        return res;
    }
}
```

### 💡 Approach 2: O(n²) ➜ O(n) | Prefix Modulo |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2845_CountOfInterestingSubarrays_Approach2.java`](./Solution2845_CountOfInterestingSubarrays_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- You’re given a 0-indexed integer array `nums`, an integer `modulo`, and an integer `k`.
- A subarray `nums[l..r]` is **interesting** if:
  1. Let `cnt` = number of indices `i` in `[l, r]` such that `nums[i] % modulo == k`.
  2. Then `cnt % modulo == k`.
- We need to **count** all **non-empty contiguous** subarrays that satisfy this.
**For example :** for `nums = [3, 2, 4]`, `modulo = 2`, `k = 1`
- Subarray `[3]`: `cnt = 1` (since `3 % 2 == 1`), and `1 % 2 == 1` → **Valid**
- Subarray `[3,2]`: `cnt = 1`, and `1 % 2 == 1` → **Valid**
- Subarray `[3,2,4]`: `cnt = 1`, and `1 % 2 == 1` → **Valid**
- **So count of interesting subarrays = 3**

---
**💡 Approach 1 → Using Two Pointers**

- We check all the possible subarrays in `nums` by using two pointers `i` and `j` and do directly what is asked for in the problem statement.
- **🕒 Time Complexity →** $$O(n^2)$$
---
**🛠️ Brute Force Implementation**

---
**🚀 Approach 2 → Using Prefix Modulo**

- Similar to the first approach, we first **transform** the `nums` array into a **binary array** of `0`'s and `1`'s.
- We do this by marking `1` for every elements where `nums[i] % modulo == k`, and `0` otherwise.
- Now our goal is to count all subarrays where **the number of 1’s** in that subarray satisfies `count of 1 % modulo == k`.
- We keep a running total `pre` of how many `1`’s we’ve seen as we move from **left to right**.
- At each position `i`, we look at `curr = pre % modulo`, which tells us the state or remainder of our prefix so far.
- `old prefix % modulo == (curr - k + modulo) % modulo`.
- For this, we use a **map `mpp`** that stores the **frequency** of each **prefix modulo** value.
- We also **initialize `mpp[0] = 1`** to handle cases where the subarray starts from index `0`.
- **For example :**
    - For `nums = [3, 2, 4], modulo = 2, k = 1`
  we convert it to binary: `nums = [1, 0, 0]`
  - At index `0`, prefix = 1 → `1 % 2 = 1`
    - `1 == k`, so we add 1 to result
    - We also add `mpp[(1 - 1 + 2) % 2] = mpp[0]` → that's 1
    - Total = 2
  - At index `1`, prefix = 1 → `1 % 2 = 1`
    - Again, add 1 (from mpp[0])
    - Total = 3
  - And so on...
- In short, every time we compute:
  - `curr = prefix % modulo`
  - `need = (curr - k + modulo) % modulo`
  - We add `mpp[need]` to our result, and then do `mpp[curr]++` for future use.
**Why do we use modulo math like (curr - k + modulo) % modulo?**

- Because we want to **avoid negative mods** and always **keep values within** the `[0, modulo - 1]` range.
- **At the end**, we return the `count` of valid subarrays accumulated from map lookups.
- **🕒 Time Complexity →** $$O(n)$$
---
**💻 Prefix Modulo Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-of-interesting-subarrays/solutions/6684840/)_

```java
import java.util.*;

public class Solution2845_CountOfInterestingSubarrays_Approach2 {
    public int countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
        int res = 0;
        for (int i = 0; i < nums.size(); i++) {
            int cnt = 0;
            for (int j = i; j < nums.size(); j++) {
                if (nums.get(j) % modulo == k) cnt++;
                if (cnt % modulo == k) res++;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: ✔️ Easiest Solution & Detailed Explanation ✔️ | 🌟 O(N) & O(Modulo) 🌟 | 🔥 HashMap 🔥 | 2 Solution — [`Solution2845_CountOfInterestingSubarrays_Approach3.java`](./Solution2845_CountOfInterestingSubarrays_Approach3.java)

#### 📝 Explanation

---

---

**💡 Intuition**

We want to `count` **subarrays** where the number of elements satisfying `nums[i] % modulo == k` has a `count` that is **congruent** to `k` **modulo modulo**. Instead of counting every **subarray** naively, we use **prefix sums** to track how many such elements have appeared up to each `index`. Then, using a `HashMap`, we `count` how many times a particular prefix `mod` value has **occurred**, which allows us to compute the number of valid **subarrays** ending at each **index** efficiently.

**📜🔢 Approach**

`Step 1` **Initialize**
- prefix count `prefix = 0`
- `map` to store `frequency` of `prefix % modulo`.
- Start with `0: 1` to handle base cases.

`Step 2` **Iterate through each element in the array**
- If `nums[i] % modulo == k`, increment `prefix`.
- Calculate `mod = prefix % modulo`.
- Calculate `target = (mod - k + modulo) % modulo` — this is the prefix state we need to form a valid subarray.
- Add the `frequency` of target in the `map` to the **result**.
- Update the `map` with the current mod `count`.

`Step 3` **Return the accumulated result.**

**⏳📊 Complexity**

- Time complexity : $$O(n)$$
- Space complexity: $$O(Modulo)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-of-interesting-subarrays/solutions/6685005/)_

```java
import java.util.*;

public class Solution2845_CountOfInterestingSubarrays_Approach3 
{
    public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) 
    {
        // Step 1 : Initialize result, prefix sum, and a map with base case
        long result = 0;
        int prefix = 0;
        Map<Integer, Long> map = new HashMap<>();
        map.put(0, 1L);

        // Step 2 : Traverse through nums
        for (int num : nums) 
        {
            // Step 3 : Check condition and update prefix
            if (num % modulo == k) 
            {
                prefix++;
            }

            // Step 4 : Calculate current prefix mod and target
            int mod = prefix % modulo;
            int target = (mod - k + modulo) % modulo;

            // Step 5 : Add to result and update map
            result += map.getOrDefault(target, 0L);
            map.put(mod, map.getOrDefault(mod, 0L) + 1);
        }

        // Step 6 : Return final count
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2845_CountOfInterestingSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2845_count_of_interesting_subarrays/java/Solution2845_CountOfInterestingSubarrays_Approach1Test.java)
- [`Solution2845_CountOfInterestingSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2845_count_of_interesting_subarrays/java/Solution2845_CountOfInterestingSubarrays_Approach2Test.java)
- [`Solution2845_CountOfInterestingSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2845_count_of_interesting_subarrays/java/Solution2845_CountOfInterestingSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
