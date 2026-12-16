# Problem: Minimum Number of Valid Strings to Form Target I
# Approach: 🚀 [C++/Python] Trie + DP | Dynamic Trie | Clean Breakdown 🔥
# Source: https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1:
    def minValidStrings(self, words: list[str], target: str) -> int:
        n = len(target)

        trie = {}
        for w in words:
            node = trie
            for c in w:
                if c not in node:
                    node[c] = {}
                node = node[c]

        dp = [float('inf')] * (n + 1)
        dp[0] = 0

        for i in range(n):
            if dp[i] == float('inf'):
                continue
            node = trie
            for j in range(i, n):
                if target[j] not in node:
                    break
                node = node[target[j]]
                dp[j + 1] = min(dp[j + 1], dp[i] + 1)

        return dp[n] if dp[n] != float('inf') else -1
