# Problem: Maximum Product of Subsequences With an Alternating Sum Equal to K
# Approach: [Python] Memo DP, Limit + 1 trick
# Source: https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1:
    def maxProduct(self, A: List[int], K: int, limit: int) -> int:
        N = len(A)

        @cache
        def dp(i, sign, altsum, prod, taken):
            if i == N:
                if altsum == K and taken and prod <= limit:
                    return prod
                return -1

            return max(
                dp(i + 1, sign, altsum, prod, taken),
                dp(i + 1, sign * -1, altsum + sign * A[i], min(limit + 1, prod * A[i]), 1),
            )

        ans = dp(0, 1, 0, 1, 0)
        dp.cache_clear()
        return ans
