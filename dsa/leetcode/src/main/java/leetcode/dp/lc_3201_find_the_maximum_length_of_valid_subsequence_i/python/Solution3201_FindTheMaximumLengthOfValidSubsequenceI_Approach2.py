# Problem: Find the Maximum Length of Valid Subsequence I
# Approach: 💥 Find the Max Length of Valid Subsequence I – Full Parity Domination 💻🧠
# Source: https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2:
    def maximumLength(self, nums: List[int]) -> int:
        count_even = 0
        count_odd = 0
        for num in nums:
            if num % 2 == 0:
                count_even += 1
            else:
                count_odd += 1

        even_dp = 0
        odd_dp = 0
        for num in nums:
            if num % 2 == 0:
                even_dp = max(even_dp, odd_dp + 1)
            else:
                odd_dp = max(odd_dp, even_dp + 1)

        return max(count_even, count_odd, even_dp, odd_dp)
