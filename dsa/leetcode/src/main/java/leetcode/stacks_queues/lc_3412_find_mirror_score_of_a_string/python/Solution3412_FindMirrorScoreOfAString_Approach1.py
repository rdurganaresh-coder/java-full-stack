# Problem: Find Mirror Score of a String
# Approach: [Python3] stacks
# Source: https://leetcode.com/problems/find-mirror-score-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3412_FindMirrorScoreOfAString_Approach1:
    def calculateScore(self, s: str) -> int:
        ans = 0 
        stacks = [[] for _ in range(26)]
        for i, ch in enumerate(s): 
            v = ord(ch)-97
            if stacks[25-v]: ans += i-stacks[25-v].pop()
            else: stacks[v].append(i)
        return ans
