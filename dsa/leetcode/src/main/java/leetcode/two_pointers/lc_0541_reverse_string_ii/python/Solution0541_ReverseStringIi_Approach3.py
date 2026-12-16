# Problem: Reverse String II
# Approach: Easy Detailed Explanation in Python || 5 lines
# Source: https://leetcode.com/problems/reverse-string-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0541_ReverseStringIi_Approach3:
    def reverseStr(self, s: str, k: int) -> str:
        c = 0
        while c*k < len(s):
            s = s[:c*k] + s[c*k:c*k+k][::-1] + s[c*k+k:]
            c+=2
        return s
