# Problem: Largest Odd Number in String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/largest-odd-number-in-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1903_LargestOddNumberInString:
    def largestOddNumber(self, num: str) -> str:
        for i in range(len(num) - 1, -1, -1):
            if int(num[i]) % 2 != 0:
                return num[:i + 1]

        return ""
