# Problem: Find Smallest Letter Greater Than Target
# Approach: Easy Solution | Beats 100% | Time: O(n)
# Source: https://leetcode.com/problems/find-smallest-letter-greater-than-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0744_FindSmallestLetterGreaterThanTarget_Approach1:
    def nextGreatestLetter(self, letters: List[str], target: str) -> str:
        res = letters[0]
        flag = False

        for ch in letters:
            if not flag:
                if ch > target:
                    res = ch
                    flag = not flag
            else:
                if ch > target and ch < res:
                    res = ch

        return res
