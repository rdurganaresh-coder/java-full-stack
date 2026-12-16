# Problem: Find the K-Sum of an Array
# Approach: Binary Search Solution with Python
# Source: https://leetcode.com/problems/find-the-k-sum-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2386_FindTheKSumOfAnArray_Approach2:
    def kSum(self, nums: List[int], k: int) -> int:
        n = len(nums)
        max_sum = 0
        min_sum = 0
        for i in range(n):
            num = nums[i]
            if num>=0:
                max_sum += num
            else:
                nums[i] = -num
                min_sum += num
        if k == 1:
            return max_sum

        def check(k_large_sum):
            current_sums = [max_sum]
            for num in nums:
                new_sums = []
                for sums in reversed(current_sums):
                    s = sums-num
                    if s>=k_large_sum:
                        new_sums.append(s)
                    else:
                        break
                for new in new_sums:
                    bisect.insort(current_sums, new)
                if len(current_sums) >= k:
                    return True
            return False           


        low_bound = min_sum
        up_bound = max_sum+1
        while low_bound+1<up_bound:
            mid = (low_bound+up_bound)>>1
            if check(mid):
                low_bound = mid
            else:
                up_bound = mid
        return low_bound
