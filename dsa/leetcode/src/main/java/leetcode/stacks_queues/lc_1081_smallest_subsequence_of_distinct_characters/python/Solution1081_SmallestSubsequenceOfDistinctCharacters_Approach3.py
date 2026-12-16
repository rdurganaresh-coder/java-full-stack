# Problem: Smallest Subsequence of Distinct Characters
# Approach: greedy + monotonic stack | video solution available
# Source: https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3:
    def smallestSubsequence(self, s: str) -> str:
        last = {}

        for i, ch in enumerate(s):
            last[ch] = i

        stack = []
        in_stack = set()

        for i, ch in enumerate(s):
            if ch in in_stack:
                continue

            while (stack and stack[-1] > ch and last[stack[-1]] > i):
                in_stack.remove(stack.pop())

            stack.append(ch)
            in_stack.add(ch)

        return "".join(stack)
