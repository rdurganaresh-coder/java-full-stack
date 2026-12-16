[← Back to Strings](../../README.md)

# 🧩 #179 — Largest Number (Python)

## 📖 Problem Statement

Given a list of non-negative integers `nums`, arrange them such that they form the largest number and return it.

Since the result may be very large, so you need to return a string instead of an integer.

**Example 1:**
    
    
    **Input:** nums = [10,2]
    **Output:** "210"
    

**Example 2:**
    
    
    **Input:** nums = [3,30,34,5,9]
    **Output:** "9534330"
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0179_LargestNumber_Approach1_test.py`](../../../../../../test/python/strings/lc_0179_largest_number/Solution0179_LargestNumber_Approach1_test.py) · [`Solution0179_LargestNumber_Approach2_test.py`](../../../../../../test/python/strings/lc_0179_largest_number/Solution0179_LargestNumber_Approach2_test.py) · [`Solution0179_LargestNumber_Approach3_test.py`](../../../../../../test/python/strings/lc_0179_largest_number/Solution0179_LargestNumber_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0179_LargestNumber_Approach1.py`](./Solution0179_LargestNumber_Approach1.py)

```python
class Solution0179_LargestNumber_Approach1:
    def largestNumber(self, nums: List[int]) -> str:
        # Convert each integer to a string
        num_strings = [str(num) for num in nums]

        # Sort strings based on concatenated values
        num_strings.sort(key=lambda a: a * 10, reverse=True)

        # Handle the case where the largest number is zero
        if num_strings[0] == "0":
            return "0"

        # Concatenate sorted strings to form the largest number
        return "".join(num_strings)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0179_LargestNumber_Approach2.py`](./Solution0179_LargestNumber_Approach2.py)

```python
class Solution0179_LargestNumber_Approach2:
    def largestNumber(self, nums: List[int]) -> str:
        # Sort the numbers using Quick Sort
        self._quick_sort(nums, 0, len(nums) - 1)
        # Concatenate sorted numbers to form the largest number
        largest_num = "".join(map(str, nums))
        # Handle the case where the largest number is zero
        return "0" if largest_num[0] == "0" else largest_num

    def _quick_sort(self, nums: List[int], left: int, right: int) -> None:
        # Base case: if the range has one or no elements, it is already sorted
        if left >= right:
            return

        # Partition the array and get the pivot index
        pivot_index = self._partition(nums, left, right)

        # Recursively sort the sub-arrays
        self._quick_sort(nums, left, pivot_index - 1)
        self._quick_sort(nums, pivot_index + 1, right)

    def _partition(self, nums: List[int], left: int, right: int) -> int:
        pivot = nums[right]
        low_index = left

        # Rearrange elements so that those greater than the pivot are on the left
        for i in range(left, right):
            if self._compare(nums[i], pivot):
                nums[i], nums[low_index] = nums[low_index], nums[i]
                low_index += 1

        # Place the pivot in its correct position
        nums[low_index], nums[right] = nums[right], nums[low_index]
        return low_index

    def _compare(self, first_num: int, second_num: int) -> bool:
        # Compare concatenated strings to decide the order
        return str(first_num) + str(second_num) > str(second_num) + str(
            first_num
        )
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0179_LargestNumber_Approach3.py`](./Solution0179_LargestNumber_Approach3.py)

```python
class Solution0179_LargestNumber_Approach3:
    def largestNumber(self, nums: List[int]) -> str:
        # Sort the numbers using Merge Sort
        sorted_nums = self._merge_sort(nums, 0, len(nums) - 1)
        # Concatenate sorted numbers to form the largest number
        largest_num = "".join(map(str, sorted_nums))
        # Handle the case where the largest number is zero
        return "0" if largest_num[0] == "0" else largest_num

    def _merge_sort(self, nums: List[int], left: int, right: int) -> List[int]:
        # Base case: a single element is already sorted
        if left >= right:
            return [nums[left]]
        mid = left + (right - left) // 2

        # Recursively sort the left and right halves
        left_half = self._merge_sort(nums, left, mid)
        right_half = self._merge_sort(nums, mid + 1, right)

        # Merge the sorted halves
        return self._merge(left_half, right_half)

    def _merge(self, left_half: List[int], right_half: List[int]) -> List[int]:
        sorted_nums = []
        left_index, right_index = 0, 0

        # Merge the two halves based on custom comparison
        while left_index < len(left_half) and right_index < len(right_half):
            if self._compare(left_half[left_index], right_half[right_index]):
                sorted_nums.append(left_half[left_index])
                left_index += 1
            else:
                sorted_nums.append(right_half[right_index])
                right_index += 1

        # Append remaining elements from left half
        sorted_nums.extend(left_half[left_index:])

        # Append remaining elements from right half
        sorted_nums.extend(right_half[right_index:])
        return sorted_nums

    def _compare(self, first_num: int, second_num: int) -> bool:
        # Compare concatenated strings to decide the order
        return str(first_num) + str(second_num) > str(second_num) + str(
            first_num
        )
```
