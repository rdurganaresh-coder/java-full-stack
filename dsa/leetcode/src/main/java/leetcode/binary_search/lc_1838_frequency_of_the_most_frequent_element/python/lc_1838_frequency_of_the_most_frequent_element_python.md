[← Back to Binary Search](../../README.md)

# 🧩 #1838 — Frequency of the Most Frequent Element (Python)

## 📖 Problem Statement

The **frequency** of an element is the number of times it occurs in an array.

You are given an integer array `nums` and an integer `k`. In one operation, you can choose an index of `nums` and increment the element at that index by `1`.

Return _the**maximum possible frequency** of an element after performing **at most** _`k` _operations_.

**Example 1:**
    
    
    **Input:** nums = [1,2,4], k = 5
    **Output:** 3**Explanation:** Increment the first element three times and the second element two times to make nums = [4,4,4].
    4 has a frequency of 3.

**Example 2:**
    
    
    **Input:** nums = [1,4,8,13], k = 5
    **Output:** 2
    **Explanation:** There are multiple optimal solutions:
    - Increment the first element three times to make nums = [4,4,8,13]. 4 has a frequency of 2.
    - Increment the second element four times to make nums = [1,8,8,13]. 8 has a frequency of 2.
    - Increment the third element five times to make nums = [1,4,13,13]. 13 has a frequency of 2.
    

**Example 3:**
    
    
    **Input:** nums = [3,9,6], k = 2
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1838_FrequencyOfTheMostFrequentElement_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1838_frequency_of_the_most_frequent_element/Solution1838_FrequencyOfTheMostFrequentElement_Approach1_test.py) · [`Solution1838_FrequencyOfTheMostFrequentElement_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1838_frequency_of_the_most_frequent_element/Solution1838_FrequencyOfTheMostFrequentElement_Approach2_test.py) · [`Solution1838_FrequencyOfTheMostFrequentElement_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1838_frequency_of_the_most_frequent_element/Solution1838_FrequencyOfTheMostFrequentElement_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1838_FrequencyOfTheMostFrequentElement_Approach1.py`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach1.py)

```python
class Solution1838_FrequencyOfTheMostFrequentElement_Approach1:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        nums.sort()
        left = 0
        ans = 0
        curr = 0

        for right in range(len(nums)):
            target = nums[right]
            curr += target

            while (right - left + 1) * target - curr > k:
                curr -= nums[left]
                left += 1

            ans = max(ans, right - left + 1)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1838_FrequencyOfTheMostFrequentElement_Approach2.py`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach2.py)

```python
class Solution1838_FrequencyOfTheMostFrequentElement_Approach2:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        nums.sort()
        left = 0
        curr = 0

        for right in range(len(nums)):
            target = nums[right]
            curr += target

            if (right - left + 1) * target - curr > k:
                curr -= nums[left]
                left += 1

        return len(nums) - left
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1838_FrequencyOfTheMostFrequentElement_Approach3.py`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach3.py)

```python
class Solution1838_FrequencyOfTheMostFrequentElement_Approach3:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        def check(i):
            target = nums[i]
            left = 0
            right = i
            best = i

            while left <= right:
                mid = (left + right) // 2
                count = i - mid + 1
                final_sum = count * target
                original_sum = prefix[i] - prefix[mid] + nums[mid]
                operations_required = final_sum - original_sum

                if operations_required > k:
                    left = mid + 1
                else:
                    best = mid
                    right = mid - 1

            return i - best + 1

        nums.sort()
        prefix = [nums[0]]

        for i in range(1, len(nums)):
            prefix.append(nums[i] + prefix[-1])

        ans = 0
        for i in range(len(nums)):
            ans = max(ans, check(i))

        return ans
```
