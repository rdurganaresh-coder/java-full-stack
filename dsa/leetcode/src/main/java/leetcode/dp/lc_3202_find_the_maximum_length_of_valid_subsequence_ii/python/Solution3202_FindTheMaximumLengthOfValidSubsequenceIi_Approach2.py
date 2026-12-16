# Problem: Find the Maximum Length of Valid Subsequence II
# Approach: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 100% 🔥 | 🌟 O(N * K) 🌟 | 🔥 2-DP + MA 🔥
# Source: https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2:
    def maximumLength(self, nums: list[int], k: int) -> int:
        # Step 1: Create a 2D DP table to track remainder transitions
        dp = [[0] * k for _ in range(k)]  # dp[prev_rem][curr_rem]
        maxLength = 0

        # Step 2: Loop through each number in the array
        for num in nums:
            current_rem = num % k

            # Step 3: Try to extend existing sequences
            for prev_rem in range(k):
                # Step 4: Update the DP table if a transition is possible
                dp[prev_rem][current_rem] = dp[current_rem][prev_rem] + 1

                # Step 5: Track the longest subsequence found so far
                maxLength = max(maxLength, dp[prev_rem][current_rem])

        # Step 6: Return the maximum length found
        return maxLength
