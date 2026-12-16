[← Back to Binary Search](../../README.md)

# 🧩 #2554 — Maximum Number of Integers to Choose From a Range I (Python)

## 📖 Problem Statement

You are given an integer array `banned` and two integers `n` and `maxSum`. You are choosing some number of integers following the below rules:

  * The chosen integers have to be in the range `[1, n]`.
  * Each integer can be chosen **at most once**.
  * The chosen integers should not be in the array `banned`.
  * The sum of the chosen integers should not exceed `maxSum`.



Return _the**maximum** number of integers you can choose following the mentioned rules_.

**Example 1:**
    
    
    **Input:** banned = [1,6,5], n = 5, maxSum = 6
    **Output:** 2
    **Explanation:** You can choose the integers 2 and 4.
    2 and 4 are from the range [1, 5], both did not appear in banned, and their sum is 6, which did not exceed maxSum.
    

**Example 2:**
    
    
    **Input:** banned = [1,2,3,4,5,6,7], n = 8, maxSum = 1
    **Output:** 0
    **Explanation:** You cannot choose any integer while following the mentioned conditions.
    

**Example 3:**
    
    
    **Input:** banned = [11], n = 7, maxSum = 50
    **Output:** 7
    **Explanation:** You can choose the integers 1, 2, 3, 4, 5, 6, and 7.
    They are from the range [1, 7], all did not appear in banned, and their sum is 28, which did not exceed maxSum.
    

**Constraints:**

  * `1 <= banned.length <= 10^4`
  * `1 <= banned[i], n <= 10^4`
  * `1 <= maxSum <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2554_maximum_number_of_integers_to_choose_from_a_range_i/Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1_test.py) · [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2554_maximum_number_of_integers_to_choose_from_a_range_i/Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2_test.py) · [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2554_maximum_number_of_integers_to_choose_from_a_range_i/Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1.py`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1.py)

```python
class Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1:
    def maxCount(self, banned: List[int], n: int, maxSum: int) -> int:
        # Sort banned array to enable binary search
        banned.sort()
        count = 0

        # Try each number from 1 to n
        for num in range(1, n + 1):
            # Skip if number is in banned array
            if self._custom_binary_search(banned, num):
                continue

            maxSum -= num
            # Break if sum exceeds our limit
            if maxSum < 0:
                break

            count += 1

        return count

    def _custom_binary_search(self, arr: List[int], target: int) -> bool:
        left, right = 0, len(arr) - 1

        while left <= right:
            mid = (left + right) // 2
            if arr[mid] == target:
                return True
            if arr[mid] > target:
                right = mid - 1
            else:
                left = mid + 1

        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2.py`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2.py)

```python
class Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach2:
    def maxCount(self, banned: list[int], n: int, maxSum: int) -> int:
        # Sort the banned list
        banned.sort()

        banned_idx = 0
        count = 0

        # Check each number from 1 to n while the sum is valid
        for num in range(1, n + 1):
            # Skip if the current number is in the banned list
            if banned_idx < len(banned) and banned[banned_idx] == num:
                # Handle duplicate banned numbers
                while banned_idx < len(banned) and banned[banned_idx] == num:
                    banned_idx += 1
            else:
                # Include the current number if possible
                maxSum -= num
                if maxSum >= 0:
                    count += 1
                else:
                    break

        return count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3.py`](./Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3.py)

```python
class Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach3:
    def maxCount(self, banned: list[int], n: int, maxSum: int) -> int:
        # Store banned numbers in a set for quick lookup
        banned_set = set(banned)

        count = 0

        # Try each number from 1 to n
        for num in range(1, n + 1):
            # Skip banned numbers
            if num in banned_set:
                continue

            # Return if adding the current number exceeds maxSum
            if maxSum - num < 0:
                return count

            # Include current number
            maxSum -= num
            count += 1

        return count
```
