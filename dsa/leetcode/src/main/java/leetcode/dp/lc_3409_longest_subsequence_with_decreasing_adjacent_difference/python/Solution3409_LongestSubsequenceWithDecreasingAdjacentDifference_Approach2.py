# Problem: Longest Subsequence With Decreasing Adjacent Difference
# Approach: 🔥 O(N) DP Solution for Longest Subsequence! 🚀
# Source: https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2:
    def longestSubsequence(self, nums: List[int]) -> int:
        dp = [[0] * 301 for _ in range(301)]  # DP table
        arr = [0] * 301  # Tracks seen numbers
        ans = 0

        for num in nums:
            # Update dp for all valid differences
            for i in range(300, -1, -1):
                if arr[i]:
                    diff = abs(num - i)
                    dp[num][diff] = max(dp[num][diff], dp[i][diff] + 1)

            # Ensure smaller differences are consistent
            for i in range(299, -1, -1):
                dp[num][i] = max(dp[num][i], dp[num][i + 1])

            # Update the global maximum
            ans = max(ans, dp[num][0])
            arr[num] = 1  # Mark number as processed

        return ans + 1  # Add 1 for the current number
