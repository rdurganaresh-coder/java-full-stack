[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1330 — Reverse Subarray To Maximize Array Value (Python)

## 📖 Problem Statement

You are given an integer array `nums`. The _value_ of this array is defined as the sum of `|nums[i] - nums[i + 1]|` for all `0 <= i < nums.length - 1`.

You are allowed to select any subarray of the given array and reverse it. You can perform this operation **only once**.

Find maximum possible value of the final array.

**Example 1:**
    
    
    **Input:** nums = [2,3,1,5,4]
    **Output:** 10
    **Explanation:** By reversing the subarray [3,1,5] the array becomes [2,5,1,3,4] whose value is 10.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,9,24,2,1,10]
    **Output:** 68
    

**Constraints:**

  * `2 <= nums.length <= 3 * 10^4`
  * `-10^5 <= nums[i] <= 10^5`
  * The answer is guaranteed to fit in a 32-bit integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1330_reverse_subarray_to_maximize_array_value/Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1_test.py) · [`Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1330_reverse_subarray_to_maximize_array_value/Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2_test.py) · [`Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1330_reverse_subarray_to_maximize_array_value/Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach3_test.py)

### 🐍 Python 1: Java 9 Lines of Code | TC: O(n) SC: O(1) | Prefix, Suffix, Middle 2*(maxMin - minMax) | Py C++ JS Kt — [`Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1.py`](./Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1.py)

#### 📝 Explanation

**TL;DR**

Reversing a subarray only changes the **two edges at its ends**; every edge inside keeps the same `|x - y|`. So the answer is `base + best gain`, and there are only three kinds of reversal to check, all in one pass:

| Reversal | Edges that change | Gain | Found by |
|---|---|---|---|
| **Prefix** `nums[0..i]` | `(i, i+1)` becomes `(0, i+1)` | `abs(nums[i+1] - nums[0]) - abs(nums[i] - nums[i+1])` | max over `i` |
| **Suffix** `nums[i+1..n-1]` | `(i, i+1)` becomes `(i, n-1)` | `abs(nums[i] - nums[n-1]) - abs(nums[i] - nums[i+1])` | max over `i` |
| **Middle** (both ends inside) | two edges change | `2 * (maxMin - minMax)` | `maxMin` = largest **smaller** element of a pair, `minMax` = smallest **larger** element of a pair |

**O(n) time, O(1) space, one pass, 9 lines of logic in Java.** I first posted these 9 lines in 2021 with a short derivation. This is a full rewrite: the same code (now in 5 languages), a proof of the middle-reversal formula, a trace on Example 1, measured runtimes, the bugs that are easy to make, and follow-ups.

---

**Intuition**

Call `|nums[i] - nums[i+1]|` the **edge** `i`, and `base` the sum of all edges (the value with no reversal).

Reverse `nums[l..r]`. Inside the block the same neighbours are still neighbours (in the opposite order), so those edges do not change. Only the two **boundary** edges change:

**Case 1: the block starts at index 0 (prefix).** There is no `a`, so only the right edge changes: `|b - d|` becomes `|nums[0] - d|`. With `i = r`, that is `abs(nums[i+1] - nums[0]) - abs(nums[i] - nums[i+1])`.

**Case 2: the block ends at index n-1 (suffix).** There is no `d`: `|a - b|` becomes `|a - nums[n-1]|`. With `i = l - 1`, that is `abs(nums[i] - nums[n-1]) - abs(nums[i] - nums[i+1])`.

**Case 3: both ends inside (middle).** Two pairs `P = (a, b)` and `Q = (c, d)`. Think of each pair as an interval on the number line, `[min, max]`.

- If the two intervals **overlap**, the gain is `<= 0` (reversing cannot help).
- If `P` lies **completely below** `Q` (`max(a, b) <= min(c, d)`), every absolute value opens with a known sign:

The same holds with `P` and `Q` swapped (above instead of below). So the best middle gain is `2 * (maxMin - minMax)`, where

- `maxMin` = the **largest** `min(pair)` over all adjacent pairs (in my code: `secondMax`),
- `minMax` = the **smallest** `max(pair)` over all adjacent pairs (in my code: `secondMin`).

If that value is negative (all intervals overlap), `max(..., gain)` simply ignores it. And if both extremes come from the same pair, `maxMin - minMax <= 0`, so it can never be picked by mistake.

My original names come from the picture in my first post: in `... firstMin [secondMin ... secondMax] firstMax ...`, reversing the block between the two pairs earns `2 * (secondMax - secondMin)`.

---

**Approach: one pass, O(n) time, O(1) space**

The Java tab is my original 9 lines (with my original comments), now wrapped in `class Solution`. The other languages are faithful ports with shorter names: `base` = `valWithoutReverse`, `gain` = `improvementByReversing`.

---

**Trace: `nums = [2, 3, 1, 5, 4]` -> 10**

| i | pair `(nums[i], nums[i+1])` | edge | prefix gain `abs(nums[i+1] - 2) - edge` | suffix gain `abs(nums[i] - 4) - edge` | min(pair) | max(pair) |
|---|---|---|---|---|---|---|
| 0 | (2, 3) | 1 | 0 | 1 | 2 | **3** |
| 1 | (3, 1) | 2 | -1 | -1 | 1 | 3 |
| 2 | (1, 5) | 4 | -1 | -1 | 1 | 5 |
| 3 | (5, 4) | 1 | 1 | 0 | **4** | 5 |

- `base` = 1 + 2 + 4 + 1 = **8**.
- Best prefix/suffix gain = **1** (e.g. reverse the suffix `nums[1..4]` -> `[2, 4, 5, 1, 3]`, value 2 + 1 + 4 + 2 = 9).
- `maxMin` = 4 (pair `(5, 4)`), `minMax` = 3 (pair `(2, 3)`): middle gain = 2 * (4 - 3) = **2**. The block between those two pairs is `nums[1..3] = [3, 1, 5]`; reversing it gives `[2, 5, 1, 3, 4]`, value 3 + 4 + 2 + 1 = **10**.
- Answer = 8 + max(1, 2) = **10**, matching Example 1.

---

**Complexity**

| | Time | Space |
|---|---|---|
| One pass (this solution) | **O(n)** | **O(1)**: five integers |
| Brute force: try every `(l, r)`, recompute the value | O(n^3) | O(1) |
| Brute force with the "only 2 edges change" idea | O(n^2) | O(1) |

With `n` up to 3 * 10^4, O(n^2) is about 4.5 * 10^8 pair checks: too slow in most languages. The one-pass formula is what makes this a Hard.

---

**Measured runtimes (all 5 versions Accepted, 29/29)**

| Language | Runtime | Memory |
|---|---|---|
| Java (my original) | 17 ms (same on a re-submit) | 50.4 MB |
| Python3 | 96 ms | 23.4 MB |
| C++ | 2 ms | 44.1 MB |
| JavaScript | 5 ms | 65.8 MB |
| Kotlin | 20 ms (beats 100%) | 56.2 MB |

Every version is the same single O(n) loop, so the differences are judge overhead and JIT warm-up rather than algorithm. The interesting part of this problem is the formula, not the milliseconds.

I checked the formula against an O(n^3) brute force (try every reversal, recompute the value) on 5,000 random arrays with values in -6..6: all equal.

---

**Common bugs**

1. **Only computing the middle gain.** The best reversal often touches index 0 or n-1, where only **one** edge changes. Example: `[6, -6, 5, -4]` has value 32 and no middle reversal helps, but reversing the prefix `[6, -6, 5]` gives `[5, -6, 6, -4]` with value **33**. Without the prefix/suffix terms you return 32.
2. **Initializing `maxMin = 0` (or `minMax = 0`).** Values can be negative (down to -10^5). Start from `Integer.MIN_VALUE` / `Integer.MAX_VALUE` (or `-inf` / `inf`).
3. **Forgetting the factor 2.** The middle gain is `2 * (maxMin - minMax)`: both new edges grow, so the difference counts twice (see the derivation above).
4. **Starting `gain` below 0.** Reversing a single element (or nothing) is always allowed and gains 0, so `gain` starts at 0 and the answer is never below `base`.
5. **Mixing up the names.** `maxMin` is the largest of the pair minimums, `minMax` the smallest of the pair maximums. Swapping them flips the sign of the middle gain.
6. **Overflow worry.** The problem guarantees the answer fits in 32 bits, and `base` is never larger than the answer, so `int` is enough here. In a variant without that guarantee, use `long`.

---

**Follow-ups**

- **LC 1131 Maximum of Absolute Value Expression**: the same trick of opening `|x - y|` by cases and keeping only a running max/min per sign pattern.
- **LC 53 Maximum Subarray**: another "best subarray in one pass" problem, where a running best replaces trying every `(l, r)`.
- **LC 1191 K-Concatenation Maximum Sum**: another one-pass "best gain" problem where a few boundary cases (prefix, suffix, middle) cover every option.

_Explanation source: [original post](https://leetcode.com/problems/reverse-subarray-to-maximize-array-value/solutions/1607971/)_

```python
class Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1:
    def maxValueAfterReverse(self, nums: list[int]) -> int:
        n = len(nums)
        base = gain = 0
        second_min, second_max = float('inf'), float('-inf')
        for a, b in zip(nums, nums[1:]):
            d = abs(a - b)
            base += d
            gain = max(gain, abs(b - nums[0]) - d, abs(a - nums[-1]) - d)   # prefix / suffix reversal
            second_min = min(second_min, max(a, b))                         # smallest pair top
            second_max = max(second_max, min(a, b))                         # largest pair bottom
        return base + max(gain, 2 * (second_max - second_min))
```

### 🐍 Python 2: ✨SUPER EASY FOR BEGINNERS 👏 — [`Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2.py`](./Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2.py)

```python
class Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2:
    def maxValueAfterReverse(self, nums: List[int]) -> int:

        maxMin = -inf
        minMin = inf
        S = 0
        boundary = -inf
        for a,b in zip(nums[:-1], nums[1:]):
            distance = abs(a-b)
            boundary = max(boundary, max(abs(nums[-1]-a),abs(nums[0]-b))-distance)
            S += distance
            minMin = min(max(a,b), minMin)
            maxMin = max(min(a,b), maxMin)
        return S + max(2*(maxMin-minMin),boundary)
```

### 🐍 Python 3: Python || Math || Greedy — [`Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach3.py`](./Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/reverse-subarray-to-maximize-array-value/solutions/6821464/)_

```python
class Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach3:
    def maxValueAfterReverse(self, nums: List[int]) -> int:
        l = len(nums)
        s = 0
        for i in range(0, l - 1):
            s += abs(nums[i] - nums[i + 1])

        def helper(ar):
            if len(ar) < 4:
                return 0
            mn_max = min(ar[-1], ar[-2])
            ans = 0
            for i in range(l - 4, -1, -1):
                cur_max = max(ar[i], ar[i + 1])
                ans = max(ans, 2 * (mn_max - cur_max))
                mn_max = max(mn_max, min(ar[i + 1], ar[i + 2]))
            for i in range(1, l - 1):
                initial_score = abs(ar[i] - ar[i + 1])
                change_score = abs(ar[i + 1] - ar[0])
                ans = max(ans, change_score - initial_score)
            return ans

        mx = max(helper(nums), helper(nums[::-1]))
        return s + mx
```
