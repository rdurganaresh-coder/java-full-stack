# Problem: Minimum Operations to Make the Array K-Increasing
# Approach: Python (Simple HashMap)
# Source: https://leetcode.com/problems/minimum-operations-to-make-the-array-k-increasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach2:
    def kIncreasing(self, arr, k):
        n = len(arr)

        dict1 = defaultdict(list)

        for i in range(n):
            dict1[i%k].append(arr[i])

        def function(nums):
            res = []

            for num in nums:
                idx = bisect.bisect_right(res,num)

                if idx == len(res):
                    res.append(num)
                else:
                    res[idx] = num 

            return len(nums) - len(res)


        total = 0 

        for key,val in dict1.items():
            total += function(val)

        return total
