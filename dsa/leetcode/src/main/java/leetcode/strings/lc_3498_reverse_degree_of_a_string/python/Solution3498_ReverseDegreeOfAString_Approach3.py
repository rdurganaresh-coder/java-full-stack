# Problem: Reverse Degree of a String
# Approach: Python3 ||  iteration      || T/S: 99% / 90%
# Source: https://leetcode.com/problems/reverse-degree-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3498_ReverseDegreeOfAString_Approach3:
    def reverseDegree(self, s: str) -> int:

        ans, idx = 0, 1
        for ch in s:
            ans+= (123 - ord(ch)) * idx
            idx+= 1

        return ans
