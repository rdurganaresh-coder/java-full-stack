# Problem: Sum of Floored Pairs
# Approach: 1862. Sum of Floored Pairs
# Source: https://leetcode.com/problems/sum-of-floored-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1862_SumOfFlooredPairs_Approach2:
    def sumOfFlooredPairs(self, nums):
        MOD = 10**9 + 7
        max_num = max(nums)

        freq = [0] * (max_num + 1)
        for x in nums:
            freq[x] += 1

        prefix = [0] * (max_num + 1)
        for i in range(1, max_num + 1):
            prefix[i] = prefix[i - 1] + freq[i]

        ans = 0

        for x in range(1, max_num + 1):
            if freq[x] == 0:
                continue

            k = 1
            while k * x <= max_num:
                left = k * x
                right = min((k + 1) * x - 1, max_num)
                count = prefix[right] - prefix[left - 1]

                ans += freq[x] * k * count
                k += 1

        return ans % MOD
