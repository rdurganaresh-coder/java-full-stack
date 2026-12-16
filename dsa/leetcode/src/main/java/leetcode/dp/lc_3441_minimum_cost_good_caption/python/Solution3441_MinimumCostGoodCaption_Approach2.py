# Problem: Minimum Cost Good Caption
# Approach: Recursive DP, Easy To Understand 🚀, Built from Basics, Find minimum cost then generate string.
# Source: https://leetcode.com/problems/minimum-cost-good-caption/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import sys
from typing import List

class Solution3441_MinimumCostGoodCaption_Approach2:
    def __init__(self):
        self.dp = [[[-1 for _ in range(5)] for _ in range(30)] for _ in range(50001)]

    def f(self, i: int, cnt: int, pre: str, str: str) -> int:
        if i >= len(str):
            return len(str) * 26 if cnt != 3 else 0

        if self.dp[i][ord(pre) - ord('a')][cnt] != -1:
            return self.dp[i][ord(pre) - ord('a')][cnt]

        ans = len(str) * 26
        if cnt == 3 or i == 0:
            for ch in range(ord('a'), ord('z') + 1):
                ans = min(ans, abs(ord(str[i]) - ch) + self.f(i + 1, 3 if ch == ord(pre) else 1, chr(ch), str))
        else:
            ans = min(ans, abs(ord(str[i]) - ord(pre)) + self.f(i + 1, cnt + 1, pre, str))

        self.dp[i][ord(pre) - ord('a')][cnt] = ans
        return ans

    def f1(self, i: int, cnt: int, pre: str, str: str, c: List[str]) -> None:
        if i >= len(str):
            return

        ans = len(str) * 26
        me = ''
        if cnt == 3 or i == 0:
            for ch in range(ord('a'), ord('z') + 1):
                if abs(ord(str[i]) - ch) + self.f(i + 1, 3 if ch == ord(pre) else 1, chr(ch), str) < ans:
                    ans = abs(ord(str[i]) - ch) + self.f(i + 1, 3 if ch == ord(pre) else 1, chr(ch), str)
                    me = chr(ch)
        else:
            me = pre
            ans = min(ans, abs(ord(str[i]) - ord(pre)) + self.f(i + 1, cnt + 1, pre, str))

        c.append(me)
        if pre != me:
            self.f1(i + 1, 1, me, str, c)
        else:
            self.f1(i + 1, min(3, cnt + 1), me, str, c)

    def minCostGoodCaption(self, str: str) -> str:
        n = len(str)
        if n < 3:
            return ""

        self.f(0, 0, '{', str)
        ans = []
        self.f1(0, 0, '{', str, ans)
        return ''.join(ans)
