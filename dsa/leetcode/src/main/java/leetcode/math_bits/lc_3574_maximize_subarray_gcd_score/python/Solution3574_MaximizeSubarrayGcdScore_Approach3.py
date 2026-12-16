# Problem: Maximize Subarray GCD Score
# Approach: Python Hard
# Source: https://leetcode.com/problems/maximize-subarray-gcd-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3574_MaximizeSubarrayGcdScore_Approach3:
    def maxGCDScore(self, nums: List[int], k: int) -> int:
        '''
        double
        even to odd
        or add an extra factor of two

        score: length of subarray * GCD

        we can try all possible subarrays

        the doubling operation basically, we need to keep track of the 
        number of 2 factors for each seperately

        can only use the operation once for number

        so its either the minimum number of two factors, or 
        minimum number of two factors + 1

        10 ** 9 each number, so each number has factors <= 10 ** 5 unless its prime


        '''
        N = len(nums)
        best = 0

        two_factors = []

        for x in nums:
            count = 0
            while x%2==0:
                count += 1
                x = x//2

            two_factors.append(count)

        for i in range(N):
            g = nums[i]

            mn = 10000

            lookup = defaultdict(int)

            for j in range(i, N):
                g = gcd(g, nums[j])

                mn = min(mn, two_factors[j])
                lookup[two_factors[j]]+=1

                extra = 1

                if lookup[mn] <= k:
                    extra *= 2






                best = max(best, g * (j-i+1) * extra)

        return best
