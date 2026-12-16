# Problem: Longest Unequal Adjacent Groups Subsequence II
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2:
    def getWordsInLongestSubsequence(self, words, groups):
        from functools import lru_cache

        def hamming_dist(w1, w2):
            return sum(a != b for a, b in zip(w1, w2)) == 1

        n = len(words)
        @lru_cache(None)
        def dfs(i, last_group, last_word):
            if i == n:
                return []
            take = []
            if len(words[i]) == len(last_word) and hamming_dist(last_word, words[i]) and groups[i] != last_group:
                take = [words[i]] + dfs(i + 1, groups[i], words[i])
            skip = dfs(i + 1, last_group, last_word)
            return take if len(take) > len(skip) else skip

        res = []
        for i in range(n):
            curr = [words[i]] + dfs(i + 1, groups[i], words[i])
            if len(curr) > len(res):
                res = curr
        return res
