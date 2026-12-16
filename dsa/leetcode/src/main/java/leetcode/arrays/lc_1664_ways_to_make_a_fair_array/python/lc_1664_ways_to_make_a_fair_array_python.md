[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1664 — Ways to Make a Fair Array (Python)

## 📖 Problem Statement

You are given an integer array `nums`. You can choose **exactly one** index (**0-indexed**) and remove the element. Notice that the index of the elements may change after the removal.

For example, if `nums = [6,1,7,4,1]`:

  * Choosing to remove index `1` results in `nums = [6,7,4,1]`.
  * Choosing to remove index `2` results in `nums = [6,1,4,1]`.
  * Choosing to remove index `4` results in `nums = [6,1,7,4]`.



An array is **fair** if the sum of the odd-indexed values equals the sum of the even-indexed values.

Return the _**number** of indices that you could choose such that after the removal, _`nums` ___is**fair**. _

**Example 1:**
    
    
    **Input:** nums = [2,1,6,4]
    **Output:** 1
    **Explanation:**
    Remove index 0: [1,6,4] -> Even sum: 1 + 4 = 5. Odd sum: 6. Not fair.
    Remove index 1: [2,6,4] -> Even sum: 2 + 4 = 6. Odd sum: 6. Fair.
    Remove index 2: [2,1,4] -> Even sum: 2 + 4 = 6. Odd sum: 1. Not fair.
    Remove index 3: [2,1,6] -> Even sum: 2 + 6 = 8. Odd sum: 1. Not fair.
    There is 1 index that you can remove to make nums fair.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 3
    **Explanation:** You can remove any index and the remaining array is fair.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 0
    **Explanation:** You cannot make a fair array after removing any index.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1664_WaysToMakeAFairArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_1664_ways_to_make_a_fair_array/Solution1664_WaysToMakeAFairArray_Approach1_test.py) · [`Solution1664_WaysToMakeAFairArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_1664_ways_to_make_a_fair_array/Solution1664_WaysToMakeAFairArray_Approach2_test.py)

### 🐍 Python 1: Python Prefix Sum Simple Intuition — [`Solution1664_WaysToMakeAFairArray_Approach1.py`](./Solution1664_WaysToMakeAFairArray_Approach1.py)

#### 📝 Explanation

**Intuition**

The core challenge is understanding how removing an element affects the rest of the array. When you remove an element at index $i$, all elements to its right shift one position to the left. This causes a parity flip: `Even indices after i become Odd. Odd indices become Even.` Elements to the left of $i$ remain unchanged.

This intuition means that we remove an element, all the sums thereafter for even indices becomes the sums for odd indices, and vice versa.

**Approach**

To see if removing an element leads to the array becoming **fair**, we'll need to check whether or not the odd and even sums are equal.

At each index $i$, we simulate its removal and calculate the new sums. Since the even and odd sums are flipped after the removal, the equation is then as follows:

`New Even Sum = Left Even Sum + Right Odd Sum`
`New Odd Sum = Left Odd Sum + Right Even Sum`

`If New Even Sum == New Odd Sum, removing this index leads to a fair array`

Breaking this equation down:

Then, all we have to do is to find these variables, and apply this equation at each index.

**Complexity**

- Time complexity:
$O(n)$ where $n$ is the length of the array, as we iterate through the list twice.

- Space complexity:
$O(1)$ as we only store four sum variables and one counter.

_Explanation source: [original post](https://leetcode.com/problems/ways-to-make-a-fair-array/solutions/7505464/)_

```python
class Solution1664_WaysToMakeAFairArray_Approach1:
    def waysToMakeFair(self, nums: List[int]) -> int:
        total_even_sum = 0
        total_odd_sum = 0

        # Calculate total sums for even and odd indices
        for i, num in enumerate(nums):
            if i % 2 == 0:
                total_even_sum += num
            else:
                total_odd_sum += num

        ans = 0
        current_even_sum = 0
        current_odd_sum = 0

        for i, num in enumerate(nums):
            is_even = i % 2 == 0
            if is_even:
                current_even_sum += num
                # New Even Sum: (current_even_sum - num) + (total_odd_sum - current_odd_sum)
                # New Odd Sum:  (current_odd_sum) + (total_even_sum - current_even_sum)
                if current_even_sum - num + total_odd_sum - current_odd_sum == current_odd_sum + total_even_sum - current_even_sum:
                    ans += 1
            else:
                current_odd_sum += num
                # New Even Sum: (current_even_sum) + (total_odd_sum - current_odd_sum)
                # New Odd Sum:  (current_odd_sum - num) + (total_even_sum - current_even_sum)
                if current_odd_sum - num + total_even_sum - current_even_sum == current_even_sum + total_odd_sum - current_odd_sum:
                    ans += 1

        return ans
```

### 🐍 Python 2: Easy to understand Python solution — [`Solution1664_WaysToMakeAFairArray_Approach2.py`](./Solution1664_WaysToMakeAFairArray_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
After removing an element at index i, every element after i shifts left — which causes parity (even/odd index) flips for those elements.
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/ways-to-make-a-fair-array/solutions/7037071/)_

```python
class Solution1664_WaysToMakeAFairArray_Approach2:
    def waysToMakeFair(self, nums: List[int]) -> int:
        total_even, total_odd = 0, 0
        for i, num in enumerate(nums):
            if i % 2 == 0:
                total_even += num
            else:
                total_odd += num

        count = 0
        left_even = left_odd = 0

        for i, num in enumerate(nums):
            if i % 2 == 0:
                total_even -= num
            else:
                total_odd -= num

            # After removal, elements to the right shift left,
            # so their parity flips.
            if left_even + total_odd == left_odd + total_even:
                count += 1

            # Add current element to left prefix sums
            if i % 2 == 0:
                left_even += num
            else:
                left_odd += num

        return count
```
