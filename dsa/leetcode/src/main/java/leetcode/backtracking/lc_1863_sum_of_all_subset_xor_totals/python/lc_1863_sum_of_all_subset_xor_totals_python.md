[← Back to Backtracking](../../README.md)

# 🧩 #1863 — Sum of All Subset XOR Totals (Python)

## 📖 Problem Statement

The **XOR total** of an array is defined as the bitwise `XOR` of**all its elements** , or `0` if the array is**empty**.

  * For example, the **XOR total** of the array `[2,5,6]` is `2 XOR 5 XOR 6 = 1`.



Given an array `nums`, return _the**sum** of all **XOR totals** for every **subset** of _`nums`. 

**Note:** Subsets with the **same** elements should be counted **multiple** times.

An array `a` is a **subset** of an array `b` if `a` can be obtained from `b` by deleting some (possibly zero) elements of `b`.

**Example 1:**
    
    
    **Input:** nums = [1,3]
    **Output:** 6
    **Explanation:** The 4 subsets of [1,3] are:
    - The empty subset has an XOR total of 0.
    - [1] has an XOR total of 1.
    - [3] has an XOR total of 3.
    - [1,3] has an XOR total of 1 XOR 3 = 2.
    0 + 1 + 3 + 2 = 6
    

**Example 2:**
    
    
    **Input:** nums = [5,1,6]
    **Output:** 28
    **Explanation:** The 8 subsets of [5,1,6] are:
    - The empty subset has an XOR total of 0.
    - [5] has an XOR total of 5.
    - [1] has an XOR total of 1.
    - [6] has an XOR total of 6.
    - [5,1] has an XOR total of 5 XOR 1 = 4.
    - [5,6] has an XOR total of 5 XOR 6 = 3.
    - [1,6] has an XOR total of 1 XOR 6 = 7.
    - [5,1,6] has an XOR total of 5 XOR 1 XOR 6 = 2.
    0 + 5 + 1 + 6 + 4 + 3 + 7 + 2 = 28
    

**Example 3:**
    
    
    **Input:** nums = [3,4,5,6,7,8]
    **Output:** 480
    **Explanation:** The sum of all XOR totals for every subset is 480.
    

**Constraints:**

  * `1 <= nums.length <= 12`
  * `1 <= nums[i] <= 20`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1863_SumOfAllSubsetXorTotals_Approach1_test.py`](../../../../../../test/python/backtracking/lc_1863_sum_of_all_subset_xor_totals/Solution1863_SumOfAllSubsetXorTotals_Approach1_test.py) · [`Solution1863_SumOfAllSubsetXorTotals_Approach2_test.py`](../../../../../../test/python/backtracking/lc_1863_sum_of_all_subset_xor_totals/Solution1863_SumOfAllSubsetXorTotals_Approach2_test.py) · [`Solution1863_SumOfAllSubsetXorTotals_Approach3_test.py`](../../../../../../test/python/backtracking/lc_1863_sum_of_all_subset_xor_totals/Solution1863_SumOfAllSubsetXorTotals_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1863_SumOfAllSubsetXorTotals_Approach1.py`](./Solution1863_SumOfAllSubsetXorTotals_Approach1.py)

```python
class Solution1863_SumOfAllSubsetXorTotals_Approach1:
    def subsetXORSum(self, nums):

        def generate_subsets(nums, index, subset, subsets):
            # Base case: index reached end of nums
            # Add the current subset to subsets
            if index == len(nums):
                subsets.append(subset[:])
                return

            # Generate subsets with nums[i]
            subset.append(nums[index])
            generate_subsets(nums, index + 1, subset, subsets)
            subset.pop()

            # Generate subsets without nums[i]
            generate_subsets(nums, index + 1, subset, subsets)

        # Generate all of the subsets
        subsets = []
        generate_subsets(nums, 0, [], subsets)

        # Compute the XOR total for each subset and add to the result
        result = 0
        for subset in subsets:
            subset_XOR_total = 0
            for num in subset:
                subset_XOR_total ^= num
            result += subset_XOR_total

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1863_SumOfAllSubsetXorTotals_Approach2.py`](./Solution1863_SumOfAllSubsetXorTotals_Approach2.py)

```python
class Solution1863_SumOfAllSubsetXorTotals_Approach2:
    def subsetXORSum(self, nums: List[int]) -> int:

        def XOR_sum( nums: List[int], index: int, current_XOR: int) -> int:
            # Return current_XOR when all elements in nums are already considered
            if index == len(nums): return current_XOR

            # Calculate sum of subset xor with current element
            with_element = XOR_sum(nums, index + 1, current_XOR ^ nums[index])

            # Calculate sum of subset xor without current element
            without_element = XOR_sum(nums, index + 1, current_XOR)

            # Return sum of xor totals
            return with_element + without_element

        return XOR_sum(nums, 0, 0)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1863_SumOfAllSubsetXorTotals_Approach3.py`](./Solution1863_SumOfAllSubsetXorTotals_Approach3.py)

```python
class Solution1863_SumOfAllSubsetXorTotals_Approach3:
    def subsetXORSum(self, nums: List[int]) -> int:
        result = 0
        # Capture each bit that is set in any of the elements
        for num in nums:
            result |= num
        # Multiply by the number of subset XOR totals that will have each bit set
        return result << (len(nums) - 1)
```
