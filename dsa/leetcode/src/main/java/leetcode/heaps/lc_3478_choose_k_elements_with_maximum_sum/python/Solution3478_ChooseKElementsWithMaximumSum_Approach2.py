# Problem: Choose K Elements With Maximum Sum
# Approach: Python3 ||  heap, sorted range  || T/S: 99% / 87%
# Source: https://leetcode.com/problems/choose-k-elements-with-maximum-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3478_ChooseKElementsWithMaximumSum_Approach2:
    def findMaxSum(self, nums1: List[int], 
                         nums2: List[int], k: int) -> List[int]:

        n, sm, prev  = len(nums1), 0, 0
        heap, ans = [], [0] * n

        idx = sorted(range(n), key = lambda x: nums1[x])

        for i in idx:
            num1, num2 = nums1[i], nums2[i]

            if prev < num1: prv_sum = sm
            ans[i] = prv_sum

            prev = num1
            sm+= num2

            if len(heap) == k:
                sm-= heappushpop(heap, num2)
            else:
                heappush(heap, num2)    

        return ans
