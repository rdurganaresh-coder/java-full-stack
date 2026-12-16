[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2537 — Count the Number of Good Subarrays (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2537_CountTheNumberOfGoodSubarrays_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2537_count_the_number_of_good_subarrays/Solution2537_CountTheNumberOfGoodSubarrays_Approach1_test.py) · [`Solution2537_CountTheNumberOfGoodSubarrays_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2537_count_the_number_of_good_subarrays/Solution2537_CountTheNumberOfGoodSubarrays_Approach2_test.py) · [`Solution2537_CountTheNumberOfGoodSubarrays_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2537_count_the_number_of_good_subarrays/Solution2537_CountTheNumberOfGoodSubarrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2537_CountTheNumberOfGoodSubarrays_Approach1.py`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach1.py)

```python
class Solution2537_CountTheNumberOfGoodSubarrays_Approach1:
    def countGood(self, nums: List[int], k: int) -> int:
        n = len(nums)
        same, right = 0, -1
        cnt = Counter()
        ans = 0
        for left in range(n):
            while same < k and right + 1 < n:
                right += 1
                same += cnt[nums[right]]
                cnt[nums[right]] += 1
            if same >= k:
                ans += n - right
            cnt[nums[left]] -= 1
            same -= cnt[nums[left]]
        return ans
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2537_CountTheNumberOfGoodSubarrays_Approach2.py`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach2.py)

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

```python
from collections import defaultdict

class Solution2537_CountTheNumberOfGoodSubarrays_Approach2:
    def countGood(self, nums: List[int], k: int) -> int:
        freq = defaultdict(int)
        left = 0
        pair_count = 0
        good_subarrays = 0

        for right in range(len(nums)):
            pair_count += freq[nums[right]]
            freq[nums[right]] += 1

            while pair_count >= k:
                good_subarrays += len(nums) - right
                freq[nums[left]] -= 1
                pair_count -= freq[nums[left]]
                left += 1

        return good_subarrays
```

### 🐍 Python 3: 🔥🌀 NARUTO VIDEO/SHORTS (🛑 STOP MEMORIZING) 🔥🌀 - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution2537_CountTheNumberOfGoodSubarrays_Approach3.py`](./Solution2537_CountTheNumberOfGoodSubarrays_Approach3.py)

#### 📝 Explanation

**Trying to truly understand, not just memorize? 🧠**

> From core concepts to clean code, it’s all in here.. 👇🏻

---

**🎌 Welcome Shinobi!**

🎤 **[Narrator Voiceover]**
“Welcome, Shinobi! 🥷
Today’s mission comes straight from the frontlines of LeetCode...”

> 🧩 **Problem:** `2537. Count the Number of Good Subarrays`
> 🔗 Rank: *Medium*
> 🧠 Theme: Sliding Window + Frequency Count (HashMap)
> 🧪 Tactic: Count how many subarrays have at least `k` pairs of equal elements.

💬 *“It’s like figuring out how many **secret missions** have **at least `k` friendly duos** secretly helping each other.”*
(Think of each equal pair as a duo like *Naruto & Sasuke*, *Kakashi & Gai*, or *Hinata & Naruto blushing in the shadows*)

---

**🛠️ Tools for the Mission**

**❓ What is a **Pair (i, j)**?**

If `i < j` and `nums[i] == nums[j]`, that’s one valid pair.

Example:
`[1,1,1]` → pairs: (0,1), (0,2), (1,2) → 3 pairs.

---

**🔥 Strategy Shinobi Team**

- 🌀 **Naruto** – Impulsive but pushes forward (Right pointer)
- 🧊 **Sasuke** – Keeps balance and pulls back (Left pointer)
- 🧠 **Kakashi** – Tracks frequency with a HashMap
- 🍃 **Hinata** – Gently counts valid duos 💙

---

**⚔️ Let's Code!**

---

**🧪 Dry Run (Example 2) — `nums = [3,1,4,3,2,2,4]`, `k = 2`**

| Step | Left | Right | `nums[right]` | Pairs Formed | `freq` state        | Action Taken                          | Reason                                         |
|------|------|--------|---------------|---------------|----------------------|----------------------------------------|-------------------------------------------------------------|
| 0    | 0    | 0      | 3             | 0             | {3:1}                | keep expanding                         | Naruto enters, no clone yet                                |
| 1    | 0    | 1      | 1             | 0             | {3:1, 1:1}           | keep expanding                         | Just more genins arriving                                  |
| 2    | 0    | 2      | 4             | 0             | {3:1, 1:1, 4:1}      | keep expanding                         | Still no clone squads formed                               |
| 3    | 0    | 3      | 3             | 1             | {3:2, 1:1, 4:1}      | keep expanding                         | Ah, clone arrives — Naruto style!                          |
| 4    | 0    | 4      | 2             | 1             | {3:2,1:1,4:1,2:1}    | keep expanding                         | More squad, still not enough for mission                   |
| 5    | 0    | 5      | 2             | 2             | {3:2,1:1,4:1,2:2}    | valid: ans += 2                        | Hinata: “Yay! At least 2 pairs now!”                       |
| 6    | 1    | 5      | -             | 2             | (3:1,1:1,4:1,2:2)    | ans += 2                               | Sasuke trims from front, but chakra holds                 |
| 7    | 2    | 5      | -             | 2             | (3:1,1:0,4:1,2:2)    | ans += 2                               | More trimming, still valid                                 |
| 8    | 3    | 5      | -             | 2             | (3:0,1:0,4:1,2:2)    | ans += 2                               | Hinata keeps counting as Sasuke trims                      |
| 9    | 3    | 6      | 4             | 3             | {3:0,1:0,4:2,2:2}    | ans += 1                               | Another clone appears – max chakra – mission success       |

✅ Final Answer: `4`
🎉 Good Subarrays: [3,1,4,3,2,2], [3,1,4,3,2,2,4], [1,4,3,2,2,4], [4,3,2,2,4]

---

**🧠 Complexity (Chakra Usage)**

| Complexity        | Value                    | Anime Analogy                              |
|---------------|--------------------------|---------------------------------------------|
| 🕰️ Time       | O(n)                     | Naruto sprinting from left to right         |
| 🧠 Space      | O(n)                     | Kakashi’s brain tracking all ninja values   |

---

**🎯 Wrap-Up from the Ninja Council**

🎤
“Sliding window is like **chakra control**—too wide, and you lose power; too tight, and the jutsu fails. But the perfect balance gives you maximum range.”

🌟 This problem helps you master:
- HashMap frequency tracking (Kakashi’s Ninja Notes)
- Sliding window adjustment (Naruto & Sasuke tag-team)
- Smart counting with minimal effort (Hinata’s soft presence)

> **KEEP CODING SHINOBI!**

**PLEASE UPVOTE 🌀👍🏻🍜**

**[Learning and sharing as I go. If you're into that and trying to stay consistent too — come along 🍜, playlist’s up 🔗](https://www.youtube.com/playlist?list=PL4DTkjaxCA5vSLnrA8N2K_d06m3v3P4Kw)**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-good-subarrays/solutions/6654865/)_

```python
class Solution2537_CountTheNumberOfGoodSubarrays_Approach3:
    def countGood(self, nums: List[int], k: int) -> int:
        from collections import defaultdict
        freq = defaultdict(int)  # Kakashi’s logbook
        left = 0
        pairs = 0
        ans = 0

        # Naruto dashes through nums
        for right in range(len(nums)):
            val = nums[right]
            pairs += freq[val]  # More clones = more support pairs
            freq[val] += 1

            # While support ≥ k, Sasuke trims front
            while pairs >= k:
                ans += len(nums) - right
                out = nums[left]
                freq[out] -= 1
                pairs -= freq[out]
                left += 1
        return ans
```
