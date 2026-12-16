[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #870 — Advantage Shuffle (Python)

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` both of the same length. The **advantage** of `nums1` with respect to `nums2` is the number of indices `i` for which `nums1[i] > nums2[i]`.

Return _any permutation of_`nums1` _that maximizes its**advantage** with respect to _`nums2`.

**Example 1:**
    
    
    **Input:** nums1 = [2,7,11,15], nums2 = [1,10,4,11]
    **Output:** [2,11,7,15]
    

**Example 2:**
    
    
    **Input:** nums1 = [12,24,8,32], nums2 = [13,25,32,11]
    **Output:** [24,32,8,12]
    

**Constraints:**

  * `1 <= nums1.length <= 10^5`
  * `nums2.length == nums1.length`
  * `0 <= nums1[i], nums2[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0870_AdvantageShuffle_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0870_advantage_shuffle/Solution0870_AdvantageShuffle_Approach1_test.py) · [`Solution0870_AdvantageShuffle_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0870_advantage_shuffle/Solution0870_AdvantageShuffle_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0870_AdvantageShuffle_Approach1.py`](./Solution0870_AdvantageShuffle_Approach1.py)

```python
class Solution0870_AdvantageShuffle_Approach1(object):
    def advantageCount(self, A, B):
        sortedA = sorted(A)
        sortedB = sorted(B)

        # assigned[b] = list of a that are assigned to beat b
        # remaining = list of a that are not assigned to any b
        assigned = {b: [] for b in B}
        remaining = []

        # populate (assigned, remaining) appropriately
        # sortedB[j] is always the smallest unassigned element in B
        j = 0
        for a in sortedA:
            if a > sortedB[j]:
                assigned[sortedB[j]].append(a)
                j += 1
            else:
                remaining.append(a)

        # Reconstruct the answer from annotations (assigned, remaining)
        return [assigned[b].pop() if assigned[b] else remaining.pop()
                for b in B]
```

### 🐍 Python 2: Python3 | Detailed Optimal Greedy Solution 🔥🔥🔥 — [`Solution0870_AdvantageShuffle_Approach2.py`](./Solution0870_AdvantageShuffle_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used a sorting-based greedy approach to solve this problem.

We start by sorting `nums1` in ascending order, and then we turn `nums2` in to a list of tuples `(value, original_index)`, and sort them by their value.

Then we use a two pointer greedy logic to handle the rest. We iterate from the largest value of `nums2` down, and for each of those values, we check if we the largest available `nums1` value (the value at index `right`) is larger the value at `nums2`. If so we add the value at index `right` in to the result list exactly at the original position of the `nums2` value. If it is not larger, then we simply sacrifice a small value and continue on. By doing this, we use greedy to minimize our lost and maximize our profit.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/advantage-shuffle/solutions/7530277/)_

```python
class Solution0870_AdvantageShuffle_Approach2:
    def advantageCount(self, nums1: List[int], nums2: List[int]) -> List[int]:
        n = len(nums1)
        nums1.sort()
        nums2 = [(nums2[i], i) for i in range(n)]
        nums2.sort(key=lambda x: x[0])
        res = [0] * n

        left, right = 0, n-1
        for i in range(n-1, -1, -1):
            if nums1[right] > nums2[i][0]:
                res[nums2[i][1]] = nums1[right]
                right -= 1
            else:
                res[nums2[i][1]] = nums1[left]
                left += 1

        return res
```
