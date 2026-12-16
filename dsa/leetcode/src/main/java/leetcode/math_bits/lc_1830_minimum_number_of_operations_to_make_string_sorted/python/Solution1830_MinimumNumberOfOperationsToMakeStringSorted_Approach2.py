# Problem: Minimum Number of Operations to Make String Sorted
# Approach: 1830. Minimum Number of Operations to Make String Sorted
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-string-sorted/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from functools import lru_cache

class Solution1830_MinimumNumberOfOperationsToMakeStringSorted_Approach2:
    @lru_cache(None)
    def compute_factorial(self, num):
        if num <= 1:
            return 1
        return (num * self.compute_factorial(num - 1)) % (10**9 + 7)

    def makeStringSorted(self, s: str) -> int:
        mod_value = 10**9 + 7
        length = len(s)
        total_ops = 0
        char_count = [0] * 26

        for idx in range(length - 1, -1, -1):
            char_pos = ord(s[idx]) - ord('a')
            char_count[char_pos] += 1
            prefix_sum = sum(char_count[:char_pos]) * self.compute_factorial(length - idx - 1)

            for count in char_count:
                prefix_sum = (prefix_sum * pow(self.compute_factorial(count), mod_value - 2, mod_value)) % mod_value

            total_ops = (total_ops + prefix_sum) % mod_value

        return total_ops
