[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1133 — Largest Unique Number (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/largest-unique-number/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1133_LargestUniqueNumber_Approach1_test.py`](../../../../../../test/python/arrays/lc_1133_largest_unique_number/Solution1133_LargestUniqueNumber_Approach1_test.py) · [`Solution1133_LargestUniqueNumber_Approach2_test.py`](../../../../../../test/python/arrays/lc_1133_largest_unique_number/Solution1133_LargestUniqueNumber_Approach2_test.py) · [`Solution1133_LargestUniqueNumber_Approach3_test.py`](../../../../../../test/python/arrays/lc_1133_largest_unique_number/Solution1133_LargestUniqueNumber_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1133_LargestUniqueNumber_Approach1.py`](./Solution1133_LargestUniqueNumber_Approach1.py)

```python
class Solution1133_LargestUniqueNumber_Approach1:
    def largestUniqueNumber(self, nums: List[int]) -> int:
        n = len(nums)

        # If there's only one element, it's unique by default
        if n == 1:
            return nums[0]

        nums.sort(reverse=True)

        # Start from the beginning (largest numbers)
        currentIndex = 0

        while currentIndex < n:
            # If it's the first element or different from the next one, it's unique
            if (
                currentIndex == n - 1
                or nums[currentIndex] != nums[currentIndex + 1]
            ):
                return nums[currentIndex]
            # Skip duplicates
            while (
                currentIndex < n - 1
                and nums[currentIndex] == nums[currentIndex + 1]
            ):
                currentIndex += 1
            # Move to the next unique number
            currentIndex += 1

        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1133_LargestUniqueNumber_Approach2.py`](./Solution1133_LargestUniqueNumber_Approach2.py)

```python
class Solution1133_LargestUniqueNumber_Approach2:
    def largestUniqueNumber(self, nums: List[int]) -> int:
        # Create a frequency map
        frequency_map = {}
        for num in nums:
            frequency_map[num] = frequency_map.get(num, 0) + 1

        # Create a sorted OrderedDict
        sorted_map = OrderedDict(sorted(frequency_map.items(), reverse=True))

        # Find the largest unique number
        for num, freq in sorted_map.items():
            if freq == 1:
                return num

        return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1133_LargestUniqueNumber_Approach3.py`](./Solution1133_LargestUniqueNumber_Approach3.py)

```python
class Solution1133_LargestUniqueNumber_Approach3:
    def largestUniqueNumber(self, nums: List[int]) -> int:
        # Use Counter to count frequencies of numbers
        frequency_map = Counter(nums)

        # Find the largest number with frequency 1, or -1 if none found
        return max(
            (num for num, freq in frequency_map.items() if freq == 1),
            default=-1,
        )
```
