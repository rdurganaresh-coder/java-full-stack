# Problem: Shortest and Lexicographically Smallest Beautiful String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach1:
    def shortestBeautifulSubstring(self, s: str, k: int) -> str:
        n = len(s)
        for m in range(k, n + 1):
            ans = ""
            for i in range(m, n + 1):
                t = s[i - m : i]
                if (not ans or t < ans) and t.count("1") == k:
                    ans = t
            if ans:
                return ans
        return ""
