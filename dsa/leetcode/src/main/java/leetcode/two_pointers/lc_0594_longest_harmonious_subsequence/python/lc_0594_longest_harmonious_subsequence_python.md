[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #594 — Longest Harmonious Subsequence (Python)

## 📖 Problem Statement

We define a harmonious array as an array where the difference between its maximum value and its minimum value is **exactly** `1`.

Given an integer array `nums`, return the length of its longest harmonious subsequence among all its possible subsequences.

**Example 1:**

**Input:** nums = [1,3,2,2,5,2,3,7]

**Output:** 5

**Explanation:**

The longest harmonious subsequence is `[3,2,2,2,3]`.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 2

**Explanation:**

The longest harmonious subsequences are `[1,2]`, `[2,3]`, and `[3,4]`, all of which have a length of 2.

**Example 3:**

**Input:** nums = [1,1,1,1]

**Output:** 0

**Explanation:**

No harmonic subsequence exists.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0594_LongestHarmoniousSubsequence_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0594_longest_harmonious_subsequence/Solution0594_LongestHarmoniousSubsequence_Approach1_test.py) · [`Solution0594_LongestHarmoniousSubsequence_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0594_longest_harmonious_subsequence/Solution0594_LongestHarmoniousSubsequence_Approach2_test.py) · [`Solution0594_LongestHarmoniousSubsequence_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0594_longest_harmonious_subsequence/Solution0594_LongestHarmoniousSubsequence_Approach3_test.py)

### 🐍 Python 1: Easy Solution with Intuition🔥🔥|| 2 Approaches🚀 — [`Solution0594_LongestHarmoniousSubsequence_Approach1.py`](./Solution0594_LongestHarmoniousSubsequence_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Input📥**: `nums` -> *int array*
**Output📤**: `res` -> *int* : Length of longest harmonic subsequence.

> **Harmonic Subsequence:** An array where the difference between its maximum value and its minimum value is exactly `1`

1. Now think what happens if we have more than 2 different numbers in our subsequence? Can it be a harmonic subsequence?
    Ans: Obviously NO.

*So, we can conclude that our result will have exactly 2 different numbers.
Also, these 2 numbers are definitely going to be adjacent numbers(Because the difference must be 1).*

2. Does the order matter?
Ans: NO. We are just caring about the length of the subsequence in this problem, so we need not care about the order.

---

**Approach 1 (Sorting)**

<!-- Describe your approach to solving the problem. -->
1. How do we get adjacent numbers together if they exist?
    Ans: Sorting?

**Complexity**

- Time complexity: $$O(n log(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Approach 2 (HashMap)**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-harmonious-subsequence/solutions/6121992/)_

```python
class Solution0594_LongestHarmoniousSubsequence_Approach1:
    def findLHS(self, nums: List[int]) -> int:
        nums.sort()
        l, r = 0, 1
        length = 0
        while r < len(nums):
            diff = nums[r] - nums[l]
            if diff == 1:
                length = max(length, r - l + 1)
            if diff <= 1:
                r += 1
            else:
                l += 1

        return length
```

### 🐍 Python 2: Hash table vs Sort+sliding window or binay search|C++100%|Py3 89.8% — [`Solution0594_LongestHarmoniousSubsequence_Approach2.py`](./Solution0594_LongestHarmoniousSubsequence_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1st try is to use unordered_map which is slow.
If the unordered_map is changed to map, the code is even slower.
Python code is using Counter (a submodule of dict) to implement in the similar way

2nd approach is sort+ sliding window which has higher TC but faster than 1st one. If the sorting method is changed to radix sort, a 0ms code is possible.

3rd approach is to use sort + binary search which is slow but interesting.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. declare `unordered_map<int, int> freq`
2. let `n=|nums|`
3. if `n==1`, return 0
4. Use a loop to count `freq` for each x in nums
5. if `|freq|==1` return 0
6. Proceed the loop as follows

7. Python code is made by using `Counter`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
sort+ sliding windows: $O(n\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code|C++ 11ms|Python 19ms beats 89.80%**

--------
**Sliding window is using to solve hard one [LC 76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/solutions/4673600/sliding-windows-hash-tables-freq-array-0ms-beats-100/)**

[Please turn on the english subtitles if necessary]
1. 2nd approach is to use sort+ sliding window; the part of sorting can be replaced by a better sorting method.
2. The sliding window part is very standard

3. If the sorting method is changed into radix sort, a 0ms code is possible.
**Why sorting works for the harmonious subsequence?**

LC requests the longest harmonious subsequence but not a subarray.
Such a subsquence may exist or not, depending on whether there are any consecutive numbers x, x+1 in `nums` in any order.

Changing order for the elements does not matter with solving such problem; the key point is to include the most number of elements with values x or x+1 for any possible x in `nums`.

Since they want the difference between its maximum value and its minimum value is exactly 1, the sorted array can do it in quick.
I hope that helps.
**Sort + Sliding window|2ms**

**Radix sort + sliding window|0ms**

**3rd Aprroach sort + Binary search**

_Explanation source: [original post](https://leetcode.com/problems/longest-harmonious-subsequence/solutions/6900664/)_

```python
class Solution0594_LongestHarmoniousSubsequence_Approach2:
    def findLHS(self, nums: List[int]) -> int:
        n=len(nums)
        if n==1: return 0
        freq=Counter(nums)
        if len(freq)==1: return 0
        maxLen=0
        for x, f in freq.items():
            if x-1 in freq:
                maxLen=max(maxLen, f+freq[x-1])
        return maxLen
```

### 🐍 Python 3: 🔥Solution After a long Break 💯 % 🎯 |✨EASY BEGINNERS👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0594_LongestHarmoniousSubsequence_Approach3.py`](./Solution0594_LongestHarmoniousSubsequence_Approach3.py)

#### 📝 Explanation

---
---
**🧠 Intuition**

We are asked to find the length of the longest **harmonious subsequence** in an array — a subsequence where the difference between the maximum and minimum values is exactly 1.
The key observation is that for any number `x`, we only need to check if `x + 1` exists in the array and then compute the combined frequency of `x` and `x + 1`.

---

**🚀 Approach**

1. **Sort the array** (optional but simplifies understanding the problem).
2. Use a **frequency map** to count occurrences of each element.
3. Traverse through the keys:

   * For each key `x`, check if `x + 1` exists.
   * If yes, update the maximum length with `freq[x] + freq[x + 1]`.

---

**📊 Complexity**

* **Time complexity:** $O(n)$ — for building the frequency map and iterating it.
* **Space complexity:** $O(n)$ — for the frequency map.

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/longest-harmonious-subsequence/solutions/6901344/)_

```python
class Solution0594_LongestHarmoniousSubsequence_Approach3:
    def findLHS(self, nums):
        from collections import Counter
        freq = Counter(nums)
        ans = 0
        for key in freq:
            if key + 1 in freq:
                ans = max(ans, freq[key] + freq[key + 1])
        return ans
```
