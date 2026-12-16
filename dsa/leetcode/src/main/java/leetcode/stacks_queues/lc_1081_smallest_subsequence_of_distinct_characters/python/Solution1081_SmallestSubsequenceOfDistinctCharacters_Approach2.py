# Problem: Smallest Subsequence of Distinct Characters
# Approach: Smallest Subsequence of Distinct Characters | Greedy | Monotonic Stack | Beats 100%
# Source: https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2:
    def smallestSubsequence(self, s: str) -> str:
        freq = Counter(s)
        seen = set()
        stack = []

        for c in s:
            freq[c] -= 1
            if c in seen: continue

            while stack and stack[-1] > c and freq[stack[-1]]:
                seen.remove(stack.pop())

            stack.append(c)
            seen.add(c)

        return "".join(stack)
