[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1940 — Longest Common Subsequence Between Sorted Arrays (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/longest-common-subsequence-between-sorted-arrays/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1_test.py`](../../../../../../test/python/arrays/lc_1940_longest_common_subsequence_between_sorted_arrays/Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1_test.py) · [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2_test.py`](../../../../../../test/python/arrays/lc_1940_longest_common_subsequence_between_sorted_arrays/Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2_test.py) · [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3_test.py`](../../../../../../test/python/arrays/lc_1940_longest_common_subsequence_between_sorted_arrays/Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1.py`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1.py)

```python
class Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach1:
    def longestCommonSubsequence(self, arrays: List[List[int]]) -> List[int]:
        frequencies = defaultdict(int)
        longest_common_subseq = []

        # Count the frequency of each number across all arrays
        for array in arrays:
            for num in array:
                frequencies[num] += 1
                # Num is in all of the arrays
                if frequencies[num] == len(arrays):
                    longest_common_subseq.append(num)

        return longest_common_subseq
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2.py`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2.py)

```python
class Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2:
    def longestCommonSubsequence(self, arrays: List[List[int]]) -> List[int]:
        longest_common_subseq = set(arrays[0])
        for i in range(1, len(arrays)):
            longest_common_subseq = longest_common_subseq.intersection(
                set(arrays[i])
            )
        return sorted(longest_common_subseq)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3.py`](./Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3.py)

```python
class Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach3:
    def longestCommonSubsequence(self, arrays: List[List[int]]) -> List[int]:

        def longest_seq(nums1, nums2):
            longest_common_seq = []
            first = 0
            second = 0

            # Traverse through both arrays with two pointers
            # Increment the pointer with a smaller value at that index
            # When the values are equal, add to the longest common subsequence
            while first < len(nums1) and second < len(nums2):
                if nums1[first] < nums2[second]:
                    first += 1
                elif nums1[first] > nums2[second]:
                    second += 1
                else:
                    longest_common_seq.append(nums1[first])
                    first += 1
                    second += 1

            return longest_common_seq

        # Iterate through the rest of the arrays and
        # If the common subsequence is empty, return immediately
        # Else update the longest common subsequence
        longest_common_subseq = arrays[0]
        for i in range(1, len(arrays)):
            if len(longest_common_subseq) == 0:
                return longest_common_subseq
            longest_common_subseq = longest_seq(
                longest_common_subseq, arrays[i]
            )

        return longest_common_subseq
```
