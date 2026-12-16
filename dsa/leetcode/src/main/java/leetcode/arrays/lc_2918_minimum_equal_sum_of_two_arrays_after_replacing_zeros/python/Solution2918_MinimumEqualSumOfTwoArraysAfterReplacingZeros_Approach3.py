# Problem: Minimum Equal Sum of Two Arrays After Replacing Zeros
# Approach: Greedy Method|C++98.98% C 100% Py3 1-liner
# Source: https://leetcode.com/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3:
    def minSum(self, nums1: List[int], nums2: List[int]) -> int:
        sum1, zero1=sum(nums1), nums1.count(0)
        sum2, zero2=sum(nums2), nums2.count(0)
        if (zero1==0 and sum1<sum2+zero2)or(zero2==0 and sum2<sum1+zero1):
            return -1
        return max(sum1+zero1, sum2+zero2)
