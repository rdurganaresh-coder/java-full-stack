# Problem: Minimum Number of Swaps to Make the Binary String Alternating
# Approach: Easy Problem, can be solved using basics
# Source: https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-binary-string-alternating/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating:
    def minSwaps(self, s: str) -> int:
        n = len(s)
        one_count = 0
        zero_count = 0
        ans = float('inf')

        # Count the number of '1's and '0's
        for i in s:
            if i == '1':
                one_count += 1
            else:
                zero_count += 1

        # If difference > 1, alternating pattern is impossible
        if abs(one_count - zero_count) > 1:
            return -1

        # Determine which character should start the alternating sequence
        x = '0' if zero_count > one_count else '1'
        temp = 0

        # Case 1: Odd-length string → only one valid starting character
        if n % 2 != 0:
            for i in range(0, n, 2):
                if s[i] != x:
                    temp += 1
            ans = min(ans, temp)

        # Case 2: Even-length string → both '0101..' and '1010..' are possible
        else:
            p1 = 0  # Mismatch count if we start with 'x'
            p2 = 0  # Mismatch count if we start with the opposite char

            for i in range(0, n, 2):
                if s[i] != x:
                    p1 += 1
                else:
                    p2 += 1

            ans = min(ans, p1, p2)

        return ans
