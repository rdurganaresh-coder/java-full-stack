[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2190 — Most Frequent Number Following Key In an Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.**** You are also given an integer `key`, which is present in `nums`.

For every unique integer `target` in `nums`, **count** the number of times `target` immediately follows an occurrence of `key` in `nums`. In other words, count the number of indices `i` such that:

  * `0 <= i <= nums.length - 2`,
  * `nums[i] == key` and,
  * `nums[i + 1] == target`.



Return _the_`target` _with the**maximum** count_. The test cases will be generated such that the `target` with maximum count is unique.

**Example 1:**
    
    
    **Input:** nums = [1,100,200,1,100], key = 1
    **Output:** 100
    **Explanation:** For target = 100, there are 2 occurrences at indices 1 and 4 which follow an occurrence of key.
    No other integers follow an occurrence of key, so we return 100.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,3], key = 2
    **Output:** 2
    **Explanation:** For target = 2, there are 3 occurrences at indices 1, 2, and 3 which follow an occurrence of key.
    For target = 3, there is only one occurrence at index 4 which follows an occurrence of key.
    target = 2 has the maximum number of occurrences following an occurrence of key, so we return 2.
    

**Constraints:**

  * `2 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * The test cases will be generated such that the answer is unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_2190_most_frequent_number_following_key_in_an_array/Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1_test.py) · [`Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_2190_most_frequent_number_following_key_in_an_array/Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach2_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1.py`](./Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1.py)

```python
from collections import Counter

class Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1:
    def mostFrequent(self, nums: list[int], key: int) -> int:
        counts = Counter()
        for i in range(len(nums) - 1):
            if nums[i] == key:
                counts[nums[i + 1]] += 1
        res = max(counts, key=counts.get)
        return res
```

### 🐍 Python 2: Collect Followers Then Count | C++ Java Python JS — [`Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach2.py`](./Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach2.py)

#### 📝 Explanation

**Intuition**

**Only the numbers right after a key matter, so first throw everything else away.** Collect them into a list `a`, and the problem becomes "which value appears most often in `a`".

**Approach**

Loop `i` from 0 to `nums.size()-2` and, whenever `nums[i] == key`, push `nums[i+1]` into `a`. Then for every entry `a[i]`, count how many entries of `a` equal it (the inner `j` loop). When that count is larger than `max`, store the new `max` and remember the value in `y`. Return `y`.

For `nums = [1,3,1,3,1,2,5]` and `key = 1`, the followers are `a = [3,3,2]`. The first `3` has count 2, which beats `max = 0`, so `y = 3`. The second `3` ties (2 > 2 is false) and the `2` has count 1. The answer is **3**.

*Why is `y` always set?* The key is present and the tests guarantee a unique target with the largest count, so `a` is not empty.

*Why is the strict `>` safe?* The maximum count is unique, so no other value can tie it; equal counts of the same value only repeat the same `y`.

*Is it the fastest way?* No. The counting loop is quadratic in the size of `a`; a hash map would make it linear. With `nums.length` at most 1000 it is about a million steps.

**Complexity**

- Time complexity: $O(n^2)$ -- the follower list can have about $n$ entries and each is compared with all of them
- Space complexity: $O(n)$ -- the list `a`

_Explanation source: [original post](https://leetcode.com/problems/most-frequent-number-following-key-in-an-array/solutions/8613007/)_

```python
class Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach2:
    def mostFrequent(self, nums: List[int], key: int) -> int:
        cnt = 0
        a = []
        for i in range(len(nums) - 1):
            if nums[i] == key:
                a.append(nums[i + 1])
        mx = 0
        y = 0
        for i in range(len(a)):
            cnt = 0
            for j in range(len(a)):
                if a[i] == a[j]:
                    cnt += 1
            if cnt > mx:
                mx = cnt
                y = a[i]
        return y
```
