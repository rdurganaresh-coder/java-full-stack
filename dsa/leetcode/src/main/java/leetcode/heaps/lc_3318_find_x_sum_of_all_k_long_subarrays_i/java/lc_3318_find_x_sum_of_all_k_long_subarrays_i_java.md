<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3318 — Find X-Sum of All K-Long Subarrays I

### *Heaps & Priority Queues · Array, Hash Table, Sliding Window, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3318** | 🟢 Easy | Array, Hash Table, Sliding Window, Heap (Priority Queue) | [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach1.java`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach1.java) · [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach2.java`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach2.java) · [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach3.java`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of `n` integers and two integers `k` and `x`.

The **x-sum** of an array is calculated by the following procedure:

  * Count the occurrences of all elements in the array.
  * Keep only the occurrences of the top `x` most frequent elements. If two elements have the same number of occurrences, the element with the **bigger** value is considered more frequent.
  * Calculate the sum of the resulting array.



**Note** that if an array has less than `x` distinct elements, its **x-sum** is the sum of the array.

Return an integer array `answer` of length `n - k + 1` where `answer[i]` is the **x-sum** of the subarray `nums[i..i + k - 1]`.

**Example 1:**

**Input:** nums = [1,1,2,2,3,4,2,3], k = 6, x = 2

**Output:** [6,10,12]

**Explanation:**

  * For subarray `[1, 1, 2, 2, 3, 4]`, only elements 1 and 2 will be kept in the resulting array. Hence, `answer[0] = 1 + 1 + 2 + 2`.
  * For subarray `[1, 2, 2, 3, 4, 2]`, only elements 2 and 4 will be kept in the resulting array. Hence, `answer[1] = 2 + 2 + 2 + 4`. Note that 4 is kept in the array since it is bigger than 3 and 1 which occur the same number of times.
  * For subarray `[2, 2, 3, 4, 2, 3]`, only elements 2 and 3 are kept in the resulting array. Hence, `answer[2] = 2 + 2 + 2 + 3 + 3`.



**Example 2:**

**Input:** nums = [3,8,7,8,7,5], k = 2, x = 2

**Output:** [11,15,15,15,12]

**Explanation:**

Since `k == x`, `answer[i]` is equal to the sum of the subarray `nums[i..i + k - 1]`.

**Constraints:**

  * `1 <= n == nums.length <= 50`
  * `1 <= nums[i] <= 50`
  * `1 <= x <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach1.java`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach1.java)

```java
import java.util.*;

public class Solution3318_FindXSumOfAllKLongSubarraysI_Approach1 {

    public int[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        for (int i = 0; i <= n - k; ++i) {
            Map<Integer, Integer> cnt = new HashMap<>();
            for (int j = i; j < i + k; ++j) {
                cnt.put(nums[j], cnt.getOrDefault(nums[j], 0) + 1);
            }

            List<int[]> freq = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entry : cnt.entrySet()) {
                freq.add(new int[] { entry.getValue(), entry.getKey() });
            }

            freq.sort((a, b) -> b[0] != a[0] ? b[0] - a[0] : b[1] - a[1]);
            int xsum = 0;
            for (int j = 0; j < x && j < freq.size(); ++j) {
                xsum += freq.get(j)[0] * freq.get(j)[1];
            }
            ans[i] = xsum;
        }

        return ans;
    }
}
```

### 💡 Approach 2: 🌟 6ms | Beats 92.97% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach2.java`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach2.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. I slide a window of size `k` across the array.
2. I keep a frequency map for the current window.

   * Add the new right element.
   * Remove the left element when the window moves.
3. For the current window, I collect all `(value, freq)` pairs, sort them by:

   * higher frequency first, and if tied,
   * higher value first.
4. I take the first `x` pairs from that sorted list and add `value * freq` to the answer.
5. I repeat this for every window.

---

_Explanation source: [original post](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/solutions/7324993/)_

```java
import java.util.*;

public class Solution3318_FindXSumOfAllKLongSubarraysI_Approach2 {
    public int[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        int[] ans = new int[Math.max(0, n - k + 1)];
        Map<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < k; i++) {
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        ans[0] = computeXSum(freq, x);

        for (int i = k; i < n; i++) {
            int add = nums[i];
            int rem = nums[i - k];

            freq.put(add, freq.getOrDefault(add, 0) + 1);
            int fr = freq.get(rem) - 1;
            if (fr == 0) freq.remove(rem);
            else freq.put(rem, fr);

            ans[i - k + 1] = computeXSum(freq, x);
        }

        return ans;
    }

    private int computeXSum(Map<Integer, Integer> freq, int x) {
        List<int[]> items = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            items.add(new int[]{e.getKey(), e.getValue()});
        }
        items.sort((a, b) -> {
            if (a[1] != b[1]) return b[1] - a[1];
            return b[0] - a[0];
        });
        long sum = 0;
        int take = Math.min(x, items.size());
        for (int i = 0; i < take; i++) {
            sum += 1L * items.get(i)[0] * items.get(i)[1];
        }
        return (int) sum;
    }
}
```

### 💡 Approach 3: 💤100% Beats | You don't understand? You'll understand NOW! 💤 — [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach3.java`](./Solution3318_FindXSumOfAllKLongSubarraysI_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have an array of numbers and a sliding window of size `k`. For each window, we need to compute a special sum: take the top `x` most frequent numbers, and if frequencies are equal, prefer larger numbers. Then sum up all occurrences of these selected numbers in the current window.

**Key Insight:** Instead of using complex sorting for each window, we leverage the fact that numbers are limited (1-50) and use a frequency array. The real challenge is efficiently finding top `x` numbers by frequency and value without full sorting.

---
When you first see a problem like this, it seems like you'd have to do a complex sort for each subarray. But if you think about it, the solution turns out to be surprisingly simple — we use the fact that numbers range from 1 to 50, and we can get by without complex data structures.

The logic is simple: for each subarray, we count the frequencies of the numbers, then look for the number with the highest frequency x times (and, if there's a tie, the maximum value). It's like choosing the most popular guests at a party—first, we look at who came the most times, and if there are several people who came the same number, we choose the most popular one.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Subarray 0: [1,1,2,2,3,4]**
- Frequencies: 1→2, 2→2, 3→1, 4→1
- Top 2: 1 and 2 (both frequency 2) → sum = 1×2 + 2×2 = 6
- **Explanation:** Both 1 and 2 appear twice, so we take both and sum all their occurrences

**Subarray 1: [1,2,2,3,4,2]**
- Frequencies: 1→1, 2→3, 3→1, 4→1
- Top 2: 2 (frequency 3) and 4 (frequency 1, but larger than 3 and 1) → sum = 2×3 + 4×1 = 10
- **Explanation:** 2 has highest frequency, then among remaining (all frequency 1) we pick largest value 4

**Subarray 2: [2,2,3,4,2,3]**
- Frequencies: 2→3, 3→2, 4→1
- Top 2: 2 (frequency 3) and 3 (frequency 2) → sum = 2×3 + 3×2 = 12
- **Explanation:** 2 has highest frequency, 3 has next highest

**Final Result:** [6, 10, 12]

---

**<span style="color:#1E90FF">STEP 1: ITERATING THROUGH ALL SUBARRAYS</span>**

**What's happening here:**
- `n - k + 1` calculates how many subarrays of length `k` fit in array of length `n`
- For each starting position `i`, we process subarray from `i` to `i + k - 1`
- Each result slot gets the computed x-sum for its subarray

**Simply put:** We slide a window of size `k` through the array and compute our special sum for each position.

---

**<span style="color:#1E90FF">STEP 2: PREPARING FREQUENCY COUNTS</span>**

**What's happening here:**
- `frequency` array uses numbers as indexes - frequency[5] stores how many times 5 appears
- `distinctCount` helps us quickly check if we have at least `x` different numbers
- `totalSum` accumulates sum of all elements (useful for edge case)

**Simply put:** We're counting how many times each number appears in the current subarray, like taking attendance in a classroom.

---

**<span style="color:#1E90FF">STEP 3: HANDLING THE EDGE CASE</span>**

**What's happening here:**
- If we have less than `x` different numbers in the subarray, we can't pick `x` distinct ones
- In this case, the problem says to just take the sum of all elements
- This is an optimization that saves us from unnecessary work

**Simply put:** If there aren't enough different "flavors", we just take everything available.

---

**<span style="color:#1E90FF">STEP 4: FINDING TOP X NUMBERS</span>**

**What's happening here:**
- We loop `x` times to select `x` numbers
- For each selection, we scan from 50 down to 1 to find number with highest frequency
- **Key trick:** Scanning from high to low ensures that with equal frequencies, larger numbers are preferred
- We add `number × frequency` - meaning we sum ALL occurrences of that number
- Setting frequency to 0 "removes" the number from future consideration

**Why this works:**
- When frequencies are equal, the loop encounters larger numbers first (since we go 50→1)
- `bestFrequency` gets updated only when we find strictly better frequency
- So equal frequencies don't override unless we find a larger number with same frequency

**Simply put:** We're running a mini-competition `x` times - each time picking the current champion (by frequency, then by value), rewarding it, and then disqualifying it from future rounds.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-i/solutions/7325686/)_

```java
import java.util.*;

public class Solution3318_FindXSumOfAllKLongSubarraysI_Approach3 {
    public int[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        int[] result = new int[n - k + 1];  // → Create result array for all possible subarrays
    
        for (int i = 0; i < result.length; i++) {
            result[i] = calculateXSumForSubarray(nums, i, i + k - 1, x);
            //                                        ↑    ↑         ↑
            //                                        |    |         |
            //    nums - original array               |    |         → x = how many top numbers to select
            //    i - subarray start index            |    → i + k - 1 = subarray end index  
            //                                        → i = subarray start index
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3318_find_x_sum_of_all_k_long_subarrays_i/java/Solution3318_FindXSumOfAllKLongSubarraysI_Approach1Test.java)
- [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3318_find_x_sum_of_all_k_long_subarrays_i/java/Solution3318_FindXSumOfAllKLongSubarraysI_Approach2Test.java)
- [`Solution3318_FindXSumOfAllKLongSubarraysI_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3318_find_x_sum_of_all_k_long_subarrays_i/java/Solution3318_FindXSumOfAllKLongSubarraysI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
