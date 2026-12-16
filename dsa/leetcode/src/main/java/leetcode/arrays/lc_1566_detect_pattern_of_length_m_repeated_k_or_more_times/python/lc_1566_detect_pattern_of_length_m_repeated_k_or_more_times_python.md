[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1566 — Detect Pattern of Length M Repeated K or More Times (Python)

## 📖 Problem Statement

Given an array of positive integers `arr`, find a pattern of length `m` that is repeated `k` or more times.

A **pattern** is a subarray (consecutive sub-sequence) that consists of one or more values, repeated multiple times **consecutively** without overlapping. A pattern is defined by its length and the number of repetitions.

Return `true` _if there exists a pattern of length_ `m` _that is repeated_ `k` _or more times, otherwise return_ `false`.

**Example 1:**
    
    
    **Input:** arr = [1,2,4,4,4,4], m = 1, k = 3
    **Output:** true
    **Explanation:** The pattern **(4)** of length 1 is repeated 4 consecutive times. Notice that pattern can be repeated k or more times but not less.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,1,2,1,1,1,3], m = 2, k = 2
    **Output:** true
    **Explanation:** The pattern **(1,2)** of length 2 is repeated 2 consecutive times. Another valid pattern **(2,1) is** also repeated 2 times.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,1,2,1,3], m = 2, k = 3
    **Output:** false
    **Explanation:** The pattern (1,2) is of length 2 but is repeated only 2 times. There is no pattern of length 2 that is repeated 3 or more times.
    

**Constraints:**

  * `2 <= arr.length <= 100`
  * `1 <= arr[i] <= 100`
  * `1 <= m <= 100`
  * `2 <= k <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1_test.py`](../../../../../../test/python/arrays/lc_1566_detect_pattern_of_length_m_repeated_k_or_more_times/Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1_test.py) · [`Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach2_test.py`](../../../../../../test/python/arrays/lc_1566_detect_pattern_of_length_m_repeated_k_or_more_times/Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach2_test.py)

### 🐍 Python 1: 1566. Detect Pattern of Length M Repeated..., Time Complexity: O(N), Space Complexity: O(N) — [`Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1.py`](./Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/detect-pattern-of-length-m-repeated-k-or-more-times/solutions/6163527/)_

```python
class Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1:
    def containsPattern(self, nums, m, k) -> bool:
        len_nums = len(nums)
        nums_str = ','.join([str(n) for n in nums])
        i = 0
        while (i + m < len_nums):
            pattern = ','.join([','.join([str(n) for n in nums[i:i+m]])] * k)
            if (nums_str.find(pattern) >= 0):
                return True
            i += 1

        return False
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach2.py`](./Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach2.py)

```python
class Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach2:
    def containsPattern(self, a: List[int], m: int, k: int) -> bool:
        return bool(search(rf'(.{{{m}}})\1{{{k-1}}}',''.join(map(chr,a))))
```
