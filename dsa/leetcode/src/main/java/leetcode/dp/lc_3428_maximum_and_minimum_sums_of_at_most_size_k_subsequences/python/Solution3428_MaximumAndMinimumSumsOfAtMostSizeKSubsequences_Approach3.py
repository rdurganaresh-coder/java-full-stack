# Problem: Maximum and Minimum Sums of at Most Size K Subsequences
# Approach: The math behind | Clear explanation | Two Approaches | O(N log N) | My first solution write-up ^_^
# Source: https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


MOD = 1000000007

class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3:
    def minMaxSums(self, nums: List[int], k: int) -> int:

        nums.sort() 
        N = len(nums)

        # DP with Pascal's Triangle for nCr
        C = [[0] * (k + 1) for _ in range(N + 1)]
        C[0][0] = 1

        for n in range(1, N + 1):
            C[n][0] = 1
            for r in range(1, k + 1):
                C[n][r] = (C[n - 1][r - 1] + C[n - 1][r]) % MOD

        ans = 0
        # adding the iCj sum for j from 0 upto k-1
        # as i-th indexed number is k-th number
        # of consideration all the time
        for i in range(N):
            t = 0
            for j in range(k):
                if j <= i: # if i < j the iCj = 0
                    t += C[i][j] % MOD 

            ans += (t * (nums[i] + nums[N - 1 - i])) % MOD

        return ans
