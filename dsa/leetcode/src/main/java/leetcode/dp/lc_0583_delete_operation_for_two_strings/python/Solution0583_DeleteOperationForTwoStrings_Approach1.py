# Problem: Delete Operation for Two Strings
# Approach: [Beats 98.39%🔥] | Beginner Friendly Explanation🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/delete-operation-for-two-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0583_DeleteOperationForTwoStrings_Approach1:
    def minDistance(self, word1: str, word2: str) -> int:
        n, m = len(word1), len(word2)
        dp = [[0] * (m + 1) for _ in range(n + 1)]

        for i in range(1, n + 1):
            for j in range(1, m + 1):
                if word1[i-1] == word2[j-1]:
                    dp[i][j] = 1 + dp[i-1][j-1]
                else:
                    dp[i][j] = max(dp[i-1][j], dp[i][j-1])

        return n + m - 2 * dp[n][m]
