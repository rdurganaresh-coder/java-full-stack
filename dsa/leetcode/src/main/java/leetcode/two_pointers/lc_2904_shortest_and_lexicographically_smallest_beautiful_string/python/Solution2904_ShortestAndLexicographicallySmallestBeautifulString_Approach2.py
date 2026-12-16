# Problem: Shortest and Lexicographically Smallest Beautiful String
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach2:
    def shortestBeautifulSubstring(self, s: str, k: int) -> str:
        if s.count("1") < k:
            return ""
        ans = s
        left = cnt = 0
        for right, ch in enumerate(s):
            cnt += int(ch)
            while cnt > k or s[left] == "0":
                cnt -= int(s[left])
                left += 1
            if cnt == k:
                t = s[left : right + 1]
                if len(t) < len(ans) or len(t) == len(ans) and t < ans:
                    ans = t
        return ans
