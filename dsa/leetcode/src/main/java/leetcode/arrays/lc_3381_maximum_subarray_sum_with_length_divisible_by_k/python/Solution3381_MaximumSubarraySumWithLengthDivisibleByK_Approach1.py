# Problem: Maximum Subarray Sum With Length Divisible by K
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1:
    def maxSubarraySum(self, nums: List[int], k: int) -> int:
        n = len(nums)
        prefixSum = 0
        maxSum = -sys.maxsize
        kSum = [sys.maxsize // 2] * k
        kSum[k - 1] = 0
        for i in range(n):
            prefixSum += nums[i]
            maxSum = max(maxSum, prefixSum - kSum[i % k])
            kSum[i % k] = min(kSum[i % k], prefixSum)
        return maxSum
