[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1013 — Partition Array Into Three Parts With Equal Sum (Python)

## 📖 Problem Statement

Given an array of integers `arr`, return `true` if we can partition the array into three **non-empty** parts with equal sums.

Formally, we can partition the array if we can find indexes `i + 1 < j` with `(arr[0] + arr[1] + ... + arr[i] == arr[i + 1] + arr[i + 2] + ... + arr[j - 1] == arr[j] + arr[j + 1] + ... + arr[arr.length - 1])`

**Example 1:**
    
    
    **Input:** arr = [0,2,1,-6,6,-7,9,1,2,0,1]
    **Output:** true
    **Explanation:** 0 + 2 + 1 = -6 + 6 - 7 + 9 + 1 = 2 + 0 + 1
    

**Example 2:**
    
    
    **Input:** arr = [0,2,1,-6,6,7,9,-1,2,0,1]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** arr = [3,3,6,5,-2,2,5,1,-9,4]
    **Output:** true
    **Explanation:** 3 + 3 = 6 = 5 - 2 + 2 + 5 + 1 - 9 + 4
    

**Constraints:**

  * `3 <= arr.length <= 5 * 10^4`
  * `-10^4 <= arr[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1013_PartitionArrayIntoThreePartsWithEqualSum_test.py`](../../../../../../test/python/arrays/lc_1013_partition_array_into_three_parts_with_equal_sum/Solution1013_PartitionArrayIntoThreePartsWithEqualSum_test.py)

### 🐍 Python 1: Very easy and simple to understand. — [`Solution1013_PartitionArrayIntoThreePartsWithEqualSum.py`](./Solution1013_PartitionArrayIntoThreePartsWithEqualSum.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Compute the total sum of the array.
2. If the total sum is not divisible by 3, return false — we can not split it evenly into 3 parts.
3. Set a target sum = total_sum / 3.
4. Traverse the array and keep a running sum. Count how many times this sum equals the target.
5. If we encounter the target sum twice before the end of the array, then we can partition it into 3 parts (each with target sum), and the third part will automatically have the same sum.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n) time: Single loop, no nested structures.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1) space: Just counters and running sum.

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-three-parts-with-equal-sum/solutions/6887029/)_

```python
class Solution1013_PartitionArrayIntoThreePartsWithEqualSum:
    def canThreePartsEqualSum(self, arr: List[int]) -> bool:
        total = sum(arr)
        if total % 3 != 0:
            return False
        target = total // 3
        current_sum = 0
        partitions = 0
        for i in range(len(arr)):
            current_sum += arr[i]
            if current_sum == target:
                partitions += 1
                current_sum = 0
                # If we found two partitions and it's not the end, the rest must be the third
                if partitions == 2 and i < len(arr) - 1:
                    return True
        return False
```
