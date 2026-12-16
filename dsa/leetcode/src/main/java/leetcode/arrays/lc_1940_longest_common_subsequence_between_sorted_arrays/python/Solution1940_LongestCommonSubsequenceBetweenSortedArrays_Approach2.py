# Problem: Longest Common Subsequence Between Sorted Arrays
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/longest-common-subsequence-between-sorted-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1940_LongestCommonSubsequenceBetweenSortedArrays_Approach2:
    def longestCommonSubsequence(self, arrays: List[List[int]]) -> List[int]:
        longest_common_subseq = set(arrays[0])
        for i in range(1, len(arrays)):
            longest_common_subseq = longest_common_subseq.intersection(
                set(arrays[i])
            )
        return sorted(longest_common_subseq)
