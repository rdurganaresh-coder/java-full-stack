# Problem: Count and Say
# Approach: 🔥 AOT VIDEO 🎥: COUNT TITANS!? TATAKAE⚔️ 2 Methods | Non-Anime & Anime Friendly 🔥
# Source: https://leetcode.com/problems/count-and-say/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0038_CountAndSay_Approach1:
    def countAndSay(self, n: int) -> str:
        res = "1"
        for _ in range(n - 1):
            temp, i = "", 0
            while i < len(res):
                count = 1
                while i + 1 < len(res) and res[i] == res[i + 1]:
                    i += 1
                    count += 1
                temp += str(count) + res[i]
                i += 1
            res = temp
        return res
