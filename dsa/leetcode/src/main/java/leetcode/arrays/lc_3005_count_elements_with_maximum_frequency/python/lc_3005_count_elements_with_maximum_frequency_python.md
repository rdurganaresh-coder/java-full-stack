[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3005 — Count Elements With Maximum Frequency (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers.

Return _the**total frequencies** of elements in_ __`nums`  _such that those elements all have the**maximum** frequency_.

The **frequency** of an element is the number of occurrences of that element in the array.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,3,1,4]
    **Output:** 4
    **Explanation:** The elements 1 and 2 have a frequency of 2 which is the maximum frequency in the array.
    So the number of elements in the array with maximum frequency is 4.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 5
    **Explanation:** All elements of the array have a frequency of 1 which is the maximum.
    So the number of elements in the array with maximum frequency is 5.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3005_CountElementsWithMaximumFrequency_Approach1_test.py`](../../../../../../test/python/arrays/lc_3005_count_elements_with_maximum_frequency/Solution3005_CountElementsWithMaximumFrequency_Approach1_test.py) · [`Solution3005_CountElementsWithMaximumFrequency_Approach2_test.py`](../../../../../../test/python/arrays/lc_3005_count_elements_with_maximum_frequency/Solution3005_CountElementsWithMaximumFrequency_Approach2_test.py) · [`Solution3005_CountElementsWithMaximumFrequency_Approach3_test.py`](../../../../../../test/python/arrays/lc_3005_count_elements_with_maximum_frequency/Solution3005_CountElementsWithMaximumFrequency_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3005_CountElementsWithMaximumFrequency_Approach1.py`](./Solution3005_CountElementsWithMaximumFrequency_Approach1.py)

```python
class Solution3005_CountElementsWithMaximumFrequency_Approach1:
    def maxFrequencyElements(self, nums: List[int]) -> int:
        # Find the frequency of each element
        frequencies = {}
        for num in nums:
            if num in frequencies:
                frequencies[num] += 1
            else:
                frequencies[num] = 1

        # Determine the maximum frequency
        max_frequency = 0
        for frequency in frequencies.values():
            max_frequency = max(max_frequency, frequency)

        # Calculate the total frequencies of elements with the maximum frequency
        frequency_of_max_frequency = 0
        for frequency in frequencies.values():
            if frequency == max_frequency:
                frequency_of_max_frequency += 1

        return frequency_of_max_frequency * max_frequency
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3005_CountElementsWithMaximumFrequency_Approach2.py`](./Solution3005_CountElementsWithMaximumFrequency_Approach2.py)

```python
class Solution3005_CountElementsWithMaximumFrequency_Approach2:
    def maxFrequencyElements(self, nums):
        # Find the frequency of each element
        frequencies = [0] * 100
        for num in nums:
            frequencies[num - 1] += 1

        # Determine the maximum frequency, stored in the last index of the sorted array
        frequencies.sort()
        max_freq_index = len(frequencies) - 1
        total_frequencies = frequencies[max_freq_index]

        # Calculate the total frequencies of elements with the maximum frequency
        # Start from the last index and iterate right to left
        while max_freq_index > 0 and frequencies[max_freq_index] == frequencies[max_freq_index - 1]:
            total_frequencies += frequencies[max_freq_index]
            max_freq_index -= 1
        return total_frequencies
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3005_CountElementsWithMaximumFrequency_Approach3.py`](./Solution3005_CountElementsWithMaximumFrequency_Approach3.py)

```python
class Solution3005_CountElementsWithMaximumFrequency_Approach3:
    def maxFrequencyElements(self, nums):
        frequencies = {}
        max_frequency = 0
        total_frequencies = 0

        # Find the frequency of each element
        # Determine the maximum frequency
        # Calculate the total frequencies of elements with the maximum frequency
        for num in nums:
            frequencies[num] = frequencies.get(num, 0) + 1
            frequency = frequencies[num]

            # If we discover a higher frequency element
            # Update max_frequency
            # Re-set totalFrequencies to the new max frequency
            if frequency > max_frequency:
                max_frequency = frequency
                total_frequencies = frequency
            # If we find an element with the max frequency, add it to the total
            elif frequency == max_frequency:
                total_frequencies += frequency

        return total_frequencies
```
