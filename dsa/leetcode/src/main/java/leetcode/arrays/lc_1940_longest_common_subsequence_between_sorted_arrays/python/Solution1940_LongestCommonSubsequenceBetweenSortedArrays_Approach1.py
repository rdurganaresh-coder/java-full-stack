# Problem: Longest Common Subsequence Between Sorted Arrays
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/longest-common-subsequence-between-sorted-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
