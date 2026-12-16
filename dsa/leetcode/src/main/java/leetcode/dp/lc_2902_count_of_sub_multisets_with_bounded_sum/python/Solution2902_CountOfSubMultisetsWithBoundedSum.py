# Problem: Count of Sub-Multisets With Bounded Sum
# Approach: DP + Sliding window [EXPLAINED]
# Source: https://leetcode.com/problems/count-of-sub-multisets-with-bounded-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2902_CountOfSubMultisetsWithBoundedSum:
    def countSubMultisets(self, nums, l, r):
        M = 1_000_000_007
        ma = max(nums)  # maximum element
        total_sum = sum(nums)
        nums.append(0)  # clever handle case of nums having no 0

        # Create the count array
        cnt = [0] * (ma + 1)
        for v in nums:
            cnt[v] += 1

        # Sort and remove duplicates
        nums = sorted(set(nums))

        # Initialize the dp array
        dp = [0] * (total_sum + 1)
        dp[0] = cnt[0]

        for v in nums:
            for j in range(v):  # every modulo j
                cur = 0  # sum of all the appropriate DP values for the window
                p = total_sum - j  # points to left index of sliding window when the window is shifted
                while p >= 0 and (total_sum - j - p) // v <= cnt[v]:
                    cur = (cur + dp[p]) % M
                    p -= v
                for k in range(total_sum - j, -1, -v):
                    cur = (cur - dp[k] + M) % M  # take away, because dp[k] means we didn't use any occurrence of the number
                    dp[k] = (dp[k] + cur) % M
                    if p >= 0:
                        # Include the next DP in the sliding window
                        cur = (cur + dp[p]) % M
                        p -= v

        ans = 0
        for i in range(l, min(r, total_sum) + 1):
            ans = (ans + dp[i]) % M

        return ans
