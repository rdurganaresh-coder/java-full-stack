# Problem: Longest Unequal Adjacent Groups Subsequence I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach2:
    def getLongestSubsequence(self, words: List[str], groups: List[int]) -> List[str]:
        return [words[0]] + [words[i] for i in range(1, len(groups)) if groups[i] != groups[i - 1]]
