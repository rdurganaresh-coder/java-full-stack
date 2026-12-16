# Problem: Maximum Subarray Sum With Length Divisible by K
# Approach: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift ||
# Source: https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3(object):
    def maxSubarraySum(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        INF = 10**30
        minPrefix = [INF] * k
        minPrefix[0] = 0

        prefix = 0
        answer = -10**30

        for i, x in enumerate(nums):
            prefix += x
            mod = (i + 1) % k

            if minPrefix[mod] != INF:
                answer = max(answer, prefix - minPrefix[mod])

            if prefix < minPrefix[mod]:
                minPrefix[mod] = prefix

        return answer
