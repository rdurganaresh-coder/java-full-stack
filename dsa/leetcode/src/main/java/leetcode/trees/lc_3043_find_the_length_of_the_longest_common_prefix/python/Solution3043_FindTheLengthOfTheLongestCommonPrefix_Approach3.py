# Problem: Find the Length of the Longest Common Prefix
# Approach: Hash Set + Prefix Generation | without converting to strings | video solution available
# Source: https://leetcode.com/problems/find-the-length-of-the-longest-common-prefix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3:
    def digits(self, x):
        cnt = 0
        while x > 0:
            cnt += 1
            x //= 10
        return cnt

    def longestCommonPrefix(self, arr1: List[int], arr2: List[int]) -> int:
        prefixes = set()

        # storing all prefixes of arr1
        for num in arr1:
            x = num
            while x > 0:
                prefixes.add(x)
                x //= 10

        ans = 0

        # check prefixes of arr2 numbers
        for num in arr2:
            x = num
            len_ = self.digits(num)

            # checking from larger => smaller
            while x > 0:
                if x in prefixes:
                    ans = max(ans, len_)
                    # first match is the longest
                    # so we stop
                    break

                x //= 10
                len_ -= 1

        return ans
