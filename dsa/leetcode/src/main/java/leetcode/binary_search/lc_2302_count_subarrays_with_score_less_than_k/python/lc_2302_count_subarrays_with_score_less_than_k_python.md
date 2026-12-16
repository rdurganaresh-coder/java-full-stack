[← Back to Binary Search](../../README.md)

# 🧩 #2302 — Count Subarrays With Score Less Than K (Python)

## 📖 Problem Statement

The **score** of an array is defined as the **product** of its sum and its length.

  * For example, the score of `[1, 2, 3, 4, 5]` is `(1 + 2 + 3 + 4 + 5) * 5 = 75`.



Given a positive integer array `nums` and an integer `k`, return _the**number of non-empty subarrays** of_ `nums` _whose score is**strictly less** than_ `k`.

A **subarray** is a contiguous sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [2,1,4,3,5], k = 10
    **Output:** 6
    **Explanation:**
    The 6 subarrays having scores less than 10 are:
    - [2] with score 2 * 1 = 2.
    - [1] with score 1 * 1 = 1.
    - [4] with score 4 * 1 = 4.
    - [3] with score 3 * 1 = 3. 
    - [5] with score 5 * 1 = 5.
    - [2,1] with score (2 + 1) * 2 = 6.
    Note that subarrays such as [1,4] and [4,3,5] are not considered because their scores are 10 and 36 respectively, while we need scores strictly less than 10.

**Example 2:**
    
    
    **Input:** nums = [1,1,1], k = 5
    **Output:** 5
    **Explanation:**
    Every subarray except [1,1,1] has a score less than 5.
    [1,1,1] has a score (1 + 1 + 1) * 3 = 9, which is greater than 5.
    Thus, there are 5 subarrays having scores less than 5.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= 10^15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2302_CountSubarraysWithScoreLessThanK_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2302_count_subarrays_with_score_less_than_k/Solution2302_CountSubarraysWithScoreLessThanK_Approach1_test.py) · [`Solution2302_CountSubarraysWithScoreLessThanK_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2302_count_subarrays_with_score_less_than_k/Solution2302_CountSubarraysWithScoreLessThanK_Approach2_test.py) · [`Solution2302_CountSubarraysWithScoreLessThanK_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2302_count_subarrays_with_score_less_than_k/Solution2302_CountSubarraysWithScoreLessThanK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2302_CountSubarraysWithScoreLessThanK_Approach1.py`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach1.py)

```python
class Solution2302_CountSubarraysWithScoreLessThanK_Approach1:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        n = len(nums)
        res, total = 0, 0
        i = 0
        for j in range(n):
            total += nums[j]
            while i <= j and total * (j - i + 1) >= k:
                total -= nums[i]
                i += 1
            res += j - i + 1
        return res
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2302_CountSubarraysWithScoreLessThanK_Approach2.py`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach2.py)

#### 📝 Explanation

---

---

**BruteForce (TLE)**

-----

-----

**Optmise**

---

**🧠 Intuition**

If the *average* of a subarray must be **less than** `k`, we realize:

which can be rewritten as:

Thus, instead of calculating the average every time, **we can work with the sum directly** and maintain a **sliding window** to ensure that the condition holds efficiently.

---

**⚙️ Approach**

- Use a **two-pointer sliding window**:
  - Expand the window by moving the `right` pointer.
  - Maintain the current sum of the window.
  - If the condition `sum * (length of window) >= k` is **violated**, shrink the window from the left (`left++`) while adjusting the sum.
- For each valid `right`, all subarrays ending at `right` and starting between `left` and `right` (inclusive) are valid, so we add `(right - left + 1)` to the result.

---

**📊 Complexity**

- **Time Complexity:** $$O(n)$$
  Each element is processed at most twice — once when expanding the right pointer, once when moving the left pointer.

- **Space Complexity:** $$O(1)$$
  Only a few integers are used for pointers and sum, no extra memory depending on input size.

---

**DRY RUN**

---

Suppose:

Now let's **simulate step-by-step**:

---

**Initialization**

- `n = 3`
- `left = 0`
- `sum = 0`
- `count = 0`

---

**First iteration (`right = 0`)**

- `sum += nums[0] = 1`
  - Now `sum = 1`
- Check:
  `sum * (right - left + 1) = 1 * (0 - 0 + 1) = 1`
  - `1 < 4` → OK (no while loop).
- Now:
  `count += (right - left + 1) = 0 + (0 - 0 + 1) = 1`
- So `count = 1`

---

**Second iteration (`right = 1`)**

- `sum += nums[1] = 2`
  - Now `sum = 3`
- Check:
  `sum * (right - left + 1) = 3 * (1 - 0 + 1) = 3 * 2 = 6`
  - `6 >= 4` → **NOT OK** → **enter while loop**.
- Inside while loop:
  - `sum -= nums[left] = 3 - 1 = 2`
  - `left++` → `left = 1`
- Now check again:
  - `sum * (right - left + 1) = 2 * (1 - 1 + 1) = 2`
  - `2 < 4` → OK (exit while loop).
- Now:
  `count += (right - left + 1) = 1 + (1 - 1 + 1) = 1 + 1 = 2`
- So `count = 3`

---

**Third iteration (`right = 2`)**

- `sum += nums[2] = 1`
  - Now `sum = 3`
- Check:
  `sum * (right - left + 1) = 3 * (2 - 1 + 1) = 3 * 2 = 6`
  - `6 >= 4` → **NOT OK** → **enter while loop**.
- Inside while loop:
  - `sum -= nums[left] = 3 - 2 = 1`
  - `left++` → `left = 2`
- Now check again:
  - `sum * (right - left + 1) = 1 * (2 - 2 + 1) = 1`
  - `1 < 4` → OK (exit while loop).
- Now:
  `count += (right - left + 1) = 3 + (2 - 2 + 1) = 3 + 1 = 4`

---

**Final values**

- `left = 2`
- `sum = 1`
- `count = 4`

---

**Final Answer**

---

**Summary**

The **valid subarrays** are:
- `[1]` → `sum * length = 1 * 1 = 1 < 4`
- `[2]` → `sum * length = 2 * 1 = 2 < 4`
- `[1]` → `sum * length = 1 * 1 = 1 < 4`
- `[2,1]` → (this was temporarily checked but pruned by the while loop)

Thus, 4 valid subarrays total.

---

**Why is this approach used?**

This code uses a **two-pointers (sliding window)** technique to efficiently find how many **subarrays** have
`sum of elements * number of elements < k`.

Instead of checking all O(n²) subarrays, it **adjusts the window dynamically** to stay within the constraint.

---
 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/solutions/6694454/)_

```python
class Solution2302_CountSubarraysWithScoreLessThanK_Approach2:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        n = len(nums)
        left = 0
        total = 0
        count = 0

        for right in range(n):
            total += nums[right]
            while total * (right - left + 1) >= k:
                total -= nums[left]
                left += 1
            count += (right - left + 1)

        return count
```

### 🐍 Python 3: 🔥 AOT 2 Methods 💯: SUBARRAY COUNTING WARS!? TATAKAE⚔️ | Non-Anime & Anime Friendly 🔥 — [`Solution2302_CountSubarraysWithScoreLessThanK_Approach3.py`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach3.py)

#### 📝 Explanation

> 💬 I’ll be posting a fun and beginner-friendly video soon! 🔥

> 👀 Check this out for a complete walkthrough – problem, concept, code, complexity, and examples:🏃🏻‍♀️

**🛡️ What are you seeing, Eren? 🛡️**

**⚔️ Problem — 2302. Count Subarrays With Score Less Than K**

Given an array `nums` and an integer `k`,
count the number of **non-empty subarrays** where:

$$
\text{Score} = (\text{sum of subarray}) \times (\text{length of subarray})
$$

is **strictly less than** `k`.

---

**🧠 First Approach — Sliding Window (Optimized)**

(🎯 **Anime Analogy**: Think of your squad **advancing through enemy lines**. If your squad becomes too heavy (score ≥ k),
**Erwin screams**: "**Drop the extra weight and MOVE!**" 🚀)

**🔥 Plan**

- Use **two pointers** `start` and `end` to maintain a window.
- Track **sum** of elements inside.
- If `sum * (end - start + 1) >= k`, **shrink** window from the left (`start++`).
- Count all valid subarrays ending at `end` by adding `(end - start + 1)`.

**🧩 Code**

**⏳ Complexity**

- **Time:** O(n) — We visit each element at most twice.
- **Space:** O(1) — No extra data structures.

(🎤 [Hange’s crazy excitement]:
> "One pass across the battlefield and we WIN?!! 😱 How efficient!")

---

**➡️ Now moving to another way, Eren! ➡️**

**🛡️ Second Approach — Brute Force (Less Optimized)**

(🎯 **Anime Analogy**: "Let's scan every corner manually like rookies on their first expedition" 🥲)
(🎤 [Levi]: "**Tch... This is painful, but someone has to suffer.**" 😤)

**🔥 Plan**

- Try **every possible subarray**.
- For each, compute `sum` and `length`.
- Check if $$(\text{sum} \times \text{length} < k)$$
- Count if valid.

**🧩 Code**

**⚠️ Important Note**

👉 **This Brute Force approach fails for some edge cases!**

>🎤 **Erwin** (serious)*: "Because, cadet, the moment the sum gets too large, multiplying by length leads to integer overflow or timeout before we can even check!" 🔥)

Specifically:
- When **`nums` is very large** (like size \(10^5\)),
- When **values inside `nums[i]` are very large** (like \(10^5\)),
- Multiplying large numbers ➔ Causes either **wrong calculations** or **TLE** (Time Limit Exceeded).

So, brute force can **pass small test cases** but **FAILS big ones** ❌.

**⏳ Complexity**

- **Time:** O(n²) — Two nested loops.
- **Space:** O(1).

>🎤 **Levi**: "Good luck surviving 100,000 enemies by stabbing one at a time." 😤

---

**🧠 Quick Summary**

| Approach | Time Complexity | Space Complexity | Comment |
|:--------:|:---------------:|:----------------:|:--------:|
| Sliding Window | O(n) | O(1) | ✅ Efficient like Levi! |
| Brute Force | O(n²) | O(1) | ❌ Rookie mistake under Titan attack |

>🎤 **Levi**: "If you want to survive, use your head... and **use Sliding Window.** Not your fists."

---

**🚀 Final Words**

- **Sliding Window** = Genius tactical squad move ⚔️
- **Brute Force** = Rookie mistake in a real fight ☠️

---

**KEEP CODING! ⚔️💥**

**PLEASE UPVOTE! 💪🏻🔥**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/solutions/6693761/)_

```python
class Solution2302_CountSubarraysWithScoreLessThanK_Approach3:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        start = 0
        sum_ = 0
        count = 0

        for end in range(len(nums)):
            sum_ += nums[end]

            while sum_ * (end - start + 1) >= k:
                sum_ -= nums[start]
                start += 1

            count += (end - start + 1)

        return count
```
