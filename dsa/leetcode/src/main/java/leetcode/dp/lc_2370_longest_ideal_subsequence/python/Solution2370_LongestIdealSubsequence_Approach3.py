# Problem: Longest Ideal Subsequence
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/longest-ideal-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2370_LongestIdealSubsequence_Approach3:
    def longestIdealString(self, s: str, k: int) -> int:
        return (d:=[0]*123) and max(setitem(d,z:=ord(c),1+max(d[z-k:z+k+1])) or d[z] for c in s)
