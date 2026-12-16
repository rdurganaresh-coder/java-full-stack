# Problem: Sum of K Subarrays With Length at Least M
# Approach: O( n * k ) | Python |topdown recursive DP.
# Source: https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3:
    def maxSum(self, nums: List[int], k: int, m: int) -> int:
        n = len(nums)
        pref=list(accumulate(nums,initial=0))
        @cache
        def dp(i,k,can_extend):
            if n-i<k*m:
                return -inf
            if i == n:
                return 0 if k == 0 else -inf

            ans = dp(i+1,k,False)
            if can_extend:
                ans=max(ans,dp(i+1,k,True)+nums[i])
            if k > 0 and i+m<=n:
                ans = max(ans, dp(i+m,k-1,True)+pref[i+m]-pref[i])
            return ans   

        ans = dp(0,k,False)
        dp.cache_clear()
        return ans
