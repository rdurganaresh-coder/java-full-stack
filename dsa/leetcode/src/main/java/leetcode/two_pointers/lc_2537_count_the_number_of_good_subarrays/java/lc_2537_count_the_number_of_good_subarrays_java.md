<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2537 — Count the Number of Good Subarrays

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2537** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution2537_CountTheNumberOfGoodSubarrays_Approach1.java`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach1.java) · [`Solution2537_CountTheNumberOfGoodSubarrays_Approach2.java`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach2.java) · [`Solution2537_CountTheNumberOfGoodSubarrays_Approach3.java`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-good-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the number of**good** subarrays of_ `nums`.

A subarray `arr` is **good** if there are **at least**`k` pairs of indices `(i, j)` such that `i < j` and `arr[i] == arr[j]`.

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,1,1,1,1], k = 10
    **Output:** 1
    **Explanation:** The only good subarray is the array nums itself.
    

**Example 2:**
    
    
    **Input:** nums = [3,1,4,3,2,2,4], k = 2
    **Output:** 4
    **Explanation:** There are 4 different good subarrays:
    - [3,1,4,3,2,2] that has 2 pairs.
    - [3,1,4,3,2,2,4] that has 3 pairs.
    - [1,4,3,2,2,4] that has 2 pairs.
    - [4,3,2,2,4] that has 2 pairs.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i], k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2537_CountTheNumberOfGoodSubarrays_Approach1.java`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach1.java)

```java
import java.util.*;

public class Solution2537_CountTheNumberOfGoodSubarrays_Approach1 {

    public long countGood(int[] nums, int k) {
        int n = nums.length;
        int same = 0, right = -1;
        HashMap<Integer, Integer> cnt = new HashMap<>();
        long ans = 0;
        for (int left = 0; left < n; ++left) {
            while (same < k && right + 1 < n) {
                ++right;
                same += cnt.getOrDefault(nums[right], 0);
                cnt.put(nums[right], cnt.getOrDefault(nums[right], 0) + 1);
            }
            if (same >= k) {
                ans += n - right;
            }
            cnt.put(nums[left], cnt.get(nums[left]) - 1);
            same -= cnt.get(nums[left]);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Brute Force/Sliding Window |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2537_CountTheNumberOfGoodSubarrays_Approach2.java`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- We're given an array `nums` and we need to find the number of **subarrays** in nums which have **pairs of identical numbers** `>= k`.
- **For example :** if `nums = [1, 5, 1, 3]`
    - Here for the subarray `[1, 5, 1]`, the number `1` repeats twice, i.e there is one pair of identical number here.
---
**💡 Approach 1 → Brute Force**

- In this approach we simply check for the pairs of elements being `>= k` in all possible subarrays of `nums` using a nested for loop.
- **🕒 Time Complexity →** $$O(n^2)$$
- **💾 Space Complexity →** $$O(n)$$
---
**🛠️ Brute Force Implementation**

---
**🚀 Approach 2 → Sliding Window**

- Here we traverse over the subarrays of `nums` in **one traversal**.
- An important observation that we need to make here is that if a subarray has **at least** `k` **good pairs**, then all subarrays starting at the same point and ending at any element further will also be valid.
- We use a map `mpp` in this approach, where the map stores the **frequency of elements** in the current window.
- Now we traverse over the `nums` vector,
**1️⃣ Step 1 → Deducing the Pair Count**

- This is used to remove the count of the current frequency of that element in our window from the **number of pairs required** for a good subarray.
- This is because let's say an element is **present 2 times**, on adding it the 3'rd time in our window, the count of number of pairs increases by 2.
- So on adding a number, we **increase the total number of pairs in the window** by what the **previous frequency** of that number was.
    - Adding any number with frequency `x` , **increases** the number of pairs count by `x`)
    - Adding `[3, 3, 3]`, on adding the first `3`, `mpp[3] = 1`.
    - On adding the second `3`, `mpp[3] = 2`, so number of pairs formed = previous frequency.
    - On adding third `3`, `mpp[3] = 3`, so the number of pairs increased = previous frequency = 2. (it forms a pair with the first & second 3)
- Therefore we reduce the previous frequency due to the formula
- $$Count \ of \ pairs \ increased = Previous \ Frequency \ of \ the \ number \ added$$.
---
**2️⃣ Step 2 → Shrinking the Window from left**

- While we have atleast `k` pairs of identical elements in our window, we keep reducing the size of the window from the **left** and keep reducing its frequency to go through the subarrays that are formed without including elements towards the left. This mean that let's say
    - For `nums = [1, 1, 3, 1]` and `k = 2`, Here we also need to include the subarray of `[1, 3, 1]`.
    - So inorder to count that subarray good aswell, we need to **shrink the window from the left** also.
**Q.) Why do we subtract `left` here?**

**Ans.) As discussed above, a number reduces the number of pairs formed in terms of its existing frequency so we just keep reducing the existing frequency count while traversing and shrinking.**

---
**3️⃣ Step 3 → Count good subarrays starting from `[0, left-1]` & ending at `i`**

- This adds the number of valid subarrays **ending** at `i`, since all subarrays **starting** from index `0` to `left - 1` and **ending** at `i` are considered valid as it has `>= k` pairs of identicals.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**🚶‍♂️Example Walkthrough**

- For `nums = [3, 1, 4, 3, 2, 2, 4]` and `k = 2`:
  - At `i = 0` or `nums[0] = 3`:
      - **No pairs yet** → `k` remains `2`
      - `left` remains `0`
  - At `i = 1` or `nums[1] = 1`:
      - **No pairs yet** → `k` remains `2`
      - `left` remains `0`
  - At `i = 2` or `nums[2] = 4`:
      - **No pairs yet** → `k` remains `2`
      - `left` remains `0`
  - At `i = 3` or `nums[3] = 3`):
      - `3` **repeats** (previous count was `1`) → **1 pair formed**
      - **Update:** `k = 2 - 1 = 1`
      - `left` remains `0`
  - At `i = 4` or `nums[4] = 2`:
      - **First occurrence** of `2` → **No new pair** → `k` remains `1`
      - `left` remains `0`
  - At `i = 5` or `nums[5] = 2`:
      - `2` **repeats** (previous count was `1`) → **1 pair formed**
      - **Update:** `k = 1 - 1 = 0`
      - Now, window has at least `2` pairs → The while loop starts :
          - **Decrement frequency** of `nums[left]` or `nums[0] = 3`: frequency goes from `2` to `1`.
          - **Update:** `k = 0 + 1 = 1`
          - Increment `left` from `0` to `1`
      - Count valid subarrays ending at `i`:
        - `cnt += left` →  `cnt = 0 + 1 = 1`
  - At `i = 6` (`nums[6] = 4`):
      - Process `4`: **decrease** `k` by current frequency of `4` (which is `1`) → `k = 1 - 1 = 0`
      - **Update frequency** of `4`: becomes `2`
      - While loop is executed :
          - **First iteration :**
              - `nums[left] = nums[1] = 1`, **decrement** its frequency from `1` to `0`
              - **Update:** `k = 0 + 0 = 0`
              - Increment `left` from `1` to `2`
          - **Second iteration :**
              - `nums[left] = nums[2] = 4`, **decrement** its frequency from `2` to `1`
              - **Update:** `k = 0 + 1 = 1`
              - Increment `left` from `2` to `3`
      - Count valid subarrays ending at `i`:
        - `cnt += left` → `cnt = 1 + 3 = 4`.
- **Total** `cnt` = (from `i = 5`→ `1`) + (from `i = 6`→ `3`) = `4`
---
**💻 Sliding Window Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-good-subarrays/solutions/6654860/)_

```java
import java.util.*;

public class Solution2537_CountTheNumberOfGoodSubarrays_Approach2 {
    public long countGood(int[] nums, int k) {
        long cnt = 0;
        for (int i = 0; i < nums.length; i++) {
            Map<Integer, Integer> mpp = new HashMap<>();
            long pairs = 0;
            for (int j = i; j < nums.length; j++) {
                pairs += mpp.getOrDefault(nums[j], 0);
                mpp.put(nums[j], mpp.getOrDefault(nums[j], 0) + 1);
                if (pairs >= k) cnt++;
            }
        }
        return cnt;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2537_CountTheNumberOfGoodSubarrays_Approach3.java`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach3.java)

#### 📝 Explanation

---
----

---

**💡 Intuition**

The problem asks for the number of subarrays where the number of *equal pairs* is at least `k`. A **pair** is defined as any two indices `(i, j)` such that `i < j` and `nums[i] == nums[j]`.

The brute-force way would be to check all subarrays and count the number of equal pairs in each, but that would be too slow.

Instead, we can use a **sliding window** to maintain a dynamic frequency count of elements and efficiently track the number of equal pairs.

---

**🛠️ Approach**

1. Use a sliding window from left to right.
2. Maintain a frequency map (`freq`) of numbers in the current window.
3. As we expand the right end of the window:
   - Each new number `num` contributes `freq[num]` new pairs to `pairCount` (since it can pair with each previous occurrence).
4. When `pairCount >= k`, all subarrays starting at `left` and ending at or after `right` are valid.
   - Add `nums.length - right` to the count of good subarrays.
5. To try and minimize the window (while still satisfying the condition), move `left` forward and update the frequency and `pairCount`.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n)$$
  - Each element is added and removed from the window at most once, leading to linear time.
- **Space complexity:** $$O(n)$$
  - At most `n` unique elements can be stored in the frequency map.

---

**✅ Code Implementations**

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-good-subarrays/solutions/6656008/)_

```java
import java.util.*;

public class Solution2537_CountTheNumberOfGoodSubarrays_Approach3 {
    public long countGood(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        long pairCount = 0;
        long goodSubarrays = 0;

        for (int right = 0; right < nums.length; right++) {
            int count = freq.getOrDefault(nums[right], 0);
            pairCount += count;
            freq.put(nums[right], count + 1);

            while (pairCount >= k) {
                goodSubarrays += nums.length - right;
                int leftNum = nums[left++];
                int f = freq.get(leftNum);
                freq.put(leftNum, f - 1);
                pairCount -= (f - 1);
            }
        }

        return goodSubarrays;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2537_CountTheNumberOfGoodSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2537_count_the_number_of_good_subarrays/java/Solution2537_CountTheNumberOfGoodSubarrays_Approach1Test.java)
- [`Solution2537_CountTheNumberOfGoodSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2537_count_the_number_of_good_subarrays/java/Solution2537_CountTheNumberOfGoodSubarrays_Approach2Test.java)
- [`Solution2537_CountTheNumberOfGoodSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2537_count_the_number_of_good_subarrays/java/Solution2537_CountTheNumberOfGoodSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
