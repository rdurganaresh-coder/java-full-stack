# Problem: Find Maximum Non-decreasing Array Length
# Approach: 🚀 [Java/C++/Python] Optimal O(N) Greedy Monotonic Deque DP | 100% Beat Rate
# Source: https://leetcode.com/problems/find-maximum-non-decreasing-array-length/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution2945_FindMaximumNonDecreasingArrayLength:
    def findMaximumLength(self, nums: List[int]) -> int:
        n = len(nums)
        prefix = [0] * (n + 1)
        for i in range(n):
            prefix[i + 1] = prefix[i] + nums[i]

        dp = [0] * (n + 1)
        last = [0] * (n + 1)

        # Deque of indices j
        q = deque([0])

        for i in range(1, n + 1):
            while len(q) > 1 and prefix[q[1]] + last[q[1]] <= prefix[i]:
                q.popleft()

            j = q[0]
            dp[i] = dp[j] + 1
            last[i] = prefix[i] - prefix[j]

            cur_val = prefix[i] + last[i]
            while q and prefix[q[-1]] + last[q[-1]] >= cur_val:
                q.pop()

            q.append(i)

        return dp[n]
