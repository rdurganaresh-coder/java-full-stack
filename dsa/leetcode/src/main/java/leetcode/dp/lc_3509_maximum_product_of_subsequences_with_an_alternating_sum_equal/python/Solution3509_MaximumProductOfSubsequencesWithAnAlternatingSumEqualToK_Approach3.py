# Problem: Maximum Product of Subsequences With an Alternating Sum Equal to K
# Approach: Simple dp solution with clear instructions and optimisations. ✅|| Beats 93% ✅
# Source: https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3:
    def maxProduct(self, nums: List[int], k: int, limit: int) -> int:

        if k < -12 * len(nums) // 2 or k > 12 * (len(nums) - len(nums) // 2 ):
            return -1

        @cache
        def dp(index, sign, product, alt_sum, taken):

            if index == len(nums):
                if taken and alt_sum == k and product <= limit :
                    return product 
                return -1

            return max(
                dp(index+1, sign, product, alt_sum, taken),
                dp(
                    index + 1, sign * - 1, min(limit+1,product*nums[index]), 
                    alt_sum + sign * nums[index], 1
                    )
                )
            return max(take,skip)


        ans = dp(0, 1, 1, 0, 0)
        dp.cache_clear()

        return ans
