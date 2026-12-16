# Problem: Partition Array Into Two Arrays to Minimize Sum Difference
# Approach: 2035. Partition Array Into Two Arrays to Minimize Sum Difference
# Source: https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from itertools import combinations
from typing import List

class Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference_Approach1:
    def minimumDifference(self, nums: List[int]) -> int:
        n = len(nums) // 2
        total = sum(nums)

        left = nums[:n]
        right = nums[n:]

        ans = float("inf")

        for k in range(n + 1):
            leftList = sorted(sum(c) for c in combinations(left, k))
            rightList = sorted(sum(c) for c in combinations(right, n - k))

            i = 0
            j = len(rightList) - 1

            while i < len(leftList) and j >= 0:
                s1 = leftList[i] + rightList[j]
                diff = total - 2 * s1

                ans = min(ans, abs(diff))

                if diff > 0:
                    i += 1
                elif diff < 0:
                    j -= 1
                else:
                    return 0

        return ans
