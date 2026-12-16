[← Back to Strings](../../README.md)

# 🧩 #2023 — Number of Pairs of Strings With Concatenation Equal to Target (Python)

## 📖 Problem Statement

Given an array of **digit** strings `nums` and a **digit** string `target`, return _the number of pairs of indices_`(i, j)`_(where_`i != j` _) such that the**concatenation** of _`nums[i] + nums[j]`_equals_`target`.

**Example 1:**
    
    
    **Input:** nums = ["777","7","77","77"], target = "7777"
    **Output:** 4
    **Explanation:** Valid pairs are:
    - (0, 1): "777" + "7"
    - (1, 0): "7" + "777"
    - (2, 3): "77" + "77"
    - (3, 2): "77" + "77"
    

**Example 2:**
    
    
    **Input:** nums = ["123","4","12","34"], target = "1234"
    **Output:** 2
    **Explanation:** Valid pairs are:
    - (0, 1): "123" + "4"
    - (2, 3): "12" + "34"
    

**Example 3:**
    
    
    **Input:** nums = ["1","1","1"], target = "11"
    **Output:** 6
    **Explanation:** Valid pairs are:
    - (0, 1): "1" + "1"
    - (1, 0): "1" + "1"
    - (0, 2): "1" + "1"
    - (2, 0): "1" + "1"
    - (1, 2): "1" + "1"
    - (2, 1): "1" + "1"
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i].length <= 100`
  * `2 <= target.length <= 100`
  * `nums[i]` and `target` consist of digits.
  * `nums[i]` and `target` do not have leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget_test.py`](../../../../../../test/python/strings/lc_2023_number_of_pairs_of_strings_with_concatenation_equal_to_target/Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget_test.py)

### 🐍 Python 1: EASY BRUTE FORCE SOLUTION — [`Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget.py`](./Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-of-strings-with-concatenation-equal-to-target/solutions/6580557/)_

```python
class Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget:
    def numOfPairs(self, nums: List[str], target: str) -> int:
        count=0
        for i in range(len(nums)):
            for j in range(0,len(nums)):
                if(i!=j and nums[i]+nums[j]==target):
                    print(nums[i],nums[j],sep=" ",end="\n")
                    count+=1
        return count
```
