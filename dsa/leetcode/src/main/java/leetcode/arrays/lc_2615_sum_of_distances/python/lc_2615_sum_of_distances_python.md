[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2615 — Sum of Distances (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

There exists an array `arr` of length `nums.length`, where `arr[i]` is the sum of `|i - j|` over all `j` such that `nums[j] == nums[i]` and `j != i`. If there is no such `j`, set `arr[i]` to be 0.

Return the array `arr`.

**Example 1:**
    
    
    **Input:** nums = [1,3,1,1,2]
    **Output:** [5,0,3,4,0]
    **Explanation:** 
    When i = 0, nums[0] == nums[2] and nums[0] == nums[3]. Therefore, arr[0] = |0 - 2| + |0 - 3| = 5. 
    When i = 1, arr[1] = 0 because there is no other index with value 3.
    When i = 2, nums[2] == nums[0] and nums[2] == nums[3]. Therefore, arr[2] = |2 - 0| + |2 - 3| = 3. 
    When i = 3, nums[3] == nums[0] and nums[3] == nums[2]. Therefore, arr[3] = |3 - 0| + |3 - 2| = 4. 
    When i = 4, arr[4] = 0 because there is no other index with value 2. 
    
    

**Example 2:**
    
    
    **Input:** nums = [0,5,3]
    **Output:** [0,0,0]
    **Explanation:** Since each element in nums is distinct, arr[i] = 0 for all i.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`



**Note:** This question is the same as [ 2121: Intervals Between Identical Elements.](https://leetcode.com/problems/intervals-between-identical-elements/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution2615_SumOfDistances_Approach1_test.py`](../../../../../../test/python/arrays/lc_2615_sum_of_distances/Solution2615_SumOfDistances_Approach1_test.py) · [`Solution2615_SumOfDistances_Approach2_test.py`](../../../../../../test/python/arrays/lc_2615_sum_of_distances/Solution2615_SumOfDistances_Approach2_test.py) · [`Solution2615_SumOfDistances_Approach3_test.py`](../../../../../../test/python/arrays/lc_2615_sum_of_distances/Solution2615_SumOfDistances_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2615_SumOfDistances_Approach1.py`](./Solution2615_SumOfDistances_Approach1.py)

```python
class Solution2615_SumOfDistances_Approach1:
    def distance(self, nums: list[int]) -> list[int]:
        n = len(nums)
        groups = defaultdict(list)
        for i, v in enumerate(nums):
            groups[v].append(i)
        res = [0] * n
        for group in groups.values():
            total = sum(group)
            prefix_total = 0
            sz = len(group)
            for i, idx in enumerate(group):
                res[idx] = total - prefix_total * 2 + idx * (2 * i - sz)
                prefix_total += idx
        return res
```

### 🐍 Python 2: prefix sum + hash map | step wise optimization | video solution avaialble — [`Solution2615_SumOfDistances_Approach2.py`](./Solution2615_SumOfDistances_Approach2.py)

#### 📝 Explanation

**Intuition**

steps:
1. first group indices based on value
2. process each group seperately
3. pick pos i in the group say pos[i] and group has m indices
4. left contribution: (pos[i]-i0) + (pos[i]-i1) + (pos[i]-i2) +...
   left contribution : pos[i] * i - (i0+i1+i2+...) = pos[i] * i - left_sum
5. right contribution: (i4-pos[i]) + (i5-pos[i]) + (i6-pos[i]) +...
   right contribution : (i4+i5+i6+...) - pos[i] * (m-i-1) = right_sum - pos[i] * (m-i-1)
6. ans[pos[i]] = left contribution + right contribution
7. return ans array

_Explanation source: [original post](https://leetcode.com/problems/sum-of-distances/solutions/8061942/)_

```python
class Solution2615_SumOfDistances_Approach2:
    def distance(self, nums: List[int]) -> List[int]:
        n = len(nums)
        ans = [0] * n

        mp = defaultdict(list)

        for i, v in enumerate(nums):
            mp[v].append(i)

        for pos in mp.values():
            total = sum(pos)
            left_sum = 0
            m = len(pos)

            for i in range(m):
                right_sum = total - left_sum - pos[i]

                left = pos[i] * i - left_sum
                right = right_sum - pos[i] * (m - i - 1)

                ans[pos[i]] = left + right

                left_sum += pos[i]

        return ans
```

### 🐍 Python 3: From O(n²) to O(n) — Easiest Prefix Sum Trick Explained | C++ | Java | Python — [`Solution2615_SumOfDistances_Approach3.py`](./Solution2615_SumOfDistances_Approach3.py)

#### 📝 Explanation

**Intuition 🌕**

Brute force idea is simple: for each index, find all same elements and sum distances.
But that becomes **O(n²)** in worst case — too slow.

Better observation:
Group all same values together and work only within those indices.

Now instead of computing distances one by one, we split it into:
- distance to elements on the **left**
- distance to elements on the **right**

Using prefix sums, we can calculate both in **O(1)** time per index.

---

**Approach**

1. Use a hashmap:
   - key → value in array
   - value → list of indices where it appears

2. For each group of indices (`arr`):
   - Build prefix sum array `pref`

3. For each index `i` in that group:
   - Left part:
     sum of distances with all indices before it
   - Right part:
     sum of distances with all indices after it

4. Add both contributions and store result

**🔹 Left side (j < i) 🌕**

We are looking at all indices **before** `i`.

Distance we want:
(arr[i] - arr[0]) + (arr[i] - arr[1]) + ... + (arr[i] - arr[i-1])

Now instead of computing one by one, we simplify:

- There are **i elements** on the left
- Each contributes `arr[i]`

So total becomes:
i * arr[i]  −  (sum of all left elements)

That’s why:
left = i * arr[i] - pref[i-1]

👉 `pref[i-1]` already stores:
(arr[0] + arr[1] + ... + arr[i-1])

---

**🔹 Right side (j > i)**

Now look at all indices **after** `i`.

Distance:
(arr[i+1] - arr[i]) + (arr[i+2] - arr[i]) + ...

Here:
- Sum of right elements = (arr[i+1] + arr[i+2] + ...)
- Number of elements = (siz - i - 1)

So:
total = (sum of right elements) − (count * arr[i])

That’s why:
right = (pref[last] - pref[i]) - (siz-i-1) * arr[i]

👉 `pref[last] - pref[i]` gives sum of all elements after `i`

---

**✅ Final**

We just add both contributions:
res[arr[i]] = left + right

👉 This gives total distance from current index to all same elements efficiently.

**Complexity**

- Time complexity:
  O(n)

- Space complexity:
  O(n)

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-distances/solutions/8062042/)_

```python
from collections import defaultdict

class Solution2615_SumOfDistances_Approach3:
    def distance(self, nums):
        n = len(nums)
        res = [0] * n

        mp = defaultdict(list)

        for i in range(n):
            mp[nums[i]].append(i)

        for arr in mp.values():
            siz = len(arr)

            pref = [0] * siz
            pref[0] = arr[0]

            for i in range(1, siz):
                pref[i] = pref[i - 1] + arr[i]

            for i in range(siz):
                left = 0
                right = 0

                if i > 0:
                    left = i * arr[i] - pref[i - 1]

                if i < siz - 1:
                    right = (pref[siz - 1] - pref[i]) - (siz - i - 1) * arr[i]

                res[arr[i]] = left + right

        return res
```
