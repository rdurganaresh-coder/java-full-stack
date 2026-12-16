# Problem: Minimum Number of Operations to Make All Array Elements Equal to 1
# Approach: GCD Reduction + Subarray Search | [Python / C++] 
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3:
    def minOperations(self, nums: List[int]) -> int:
        n,num1,g = len(nums),0,0

        for x in nums:
            if x == 1:
                num1 += 1
            g = gcd(g, x)

        if num1 > 0:
            return n - num1
        if g > 1:
            return -1

        min_len = n
        for i in range(n):
            g = 0
            for j in range(i, n):
                g = gcd(g, nums[j])
                if g == 1:
                    min_len = min(min_len, j - i + 1)
                    break

        return min_len + n - 2
