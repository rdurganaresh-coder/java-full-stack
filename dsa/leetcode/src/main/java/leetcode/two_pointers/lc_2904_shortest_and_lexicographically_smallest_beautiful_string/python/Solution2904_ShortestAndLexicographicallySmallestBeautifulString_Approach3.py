# Problem: Shortest and Lexicographically Smallest Beautiful String
# Approach: 🧩 100% Beats! | Master Sliding Window | 3 Approachs, No Unnecessary Drama!
# Source: https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2904_ShortestAndLexicographicallySmallestBeautifulString_Approach3:
    def shortestBeautifulSubstring(self, s: str, k: int) -> str:
        ans = ""
        n = len(s)

        for i in range(n):

            oneCnt = 0
            cur = ""

            for j in range(i, n):

                cur += s[j]

                if s[j] == '1':
                    oneCnt += 1

                # More than k ones can never become valid again
                if oneCnt > k:
                    break

                if oneCnt == k:
                    if ans == "" or len(cur) < len(ans) or (len(cur) == len(ans) and cur < ans):
                        ans = cur

        return ans
