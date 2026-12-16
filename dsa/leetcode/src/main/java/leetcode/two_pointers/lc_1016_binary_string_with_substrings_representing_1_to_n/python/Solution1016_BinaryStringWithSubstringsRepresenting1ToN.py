# Problem: Binary String With Substrings Representing 1 To N
# Approach: Python3 | Detailed Sliding Window Solution | Two Solutions!!! | Optimized!!! 🔥🔥🔥
# Source: https://leetcode.com/problems/binary-string-with-substrings-representing-1-to-n/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1:
    def queryString(self, s: str, n: int) -> bool:
        for num in range(n, 0, -1):
            target = bin(num)[2:]
            length = len(target)
            left = 0
            valid = False
            for right in range(len(s)):
                while right - left + 1 > length:
                    left += 1

                if s[left:right+1] == target:
                    valid = True
                    break

            if not valid:
                return False
        return True
