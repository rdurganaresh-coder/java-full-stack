# Problem: Minimum Increments for Target Multiples in an Array
# Approach: Scuffed solution 
# Source: https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from itertools import permutations

class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach3:
    def minimumIncrements(self, nums: List[int], target: List[int]) -> int:
        target = list(set(target))
        answer = float("inf")
        nums.sort(reverse=True)
        concretenumslist = list(nums)
        for targs in permutations(target):
            nums = list(concretenumslist)
            ans = 0
            used = set()
            for t in targs:
                curr = float('inf')
                ind = -1
                for i, num in enumerate(nums):
                    if num == t or num%t==0:
                        curr = 0
                        ind = i
                        break
                    if i in used:
                        continue
                    if num<=t:
                        if t-num<curr:
                            ind = i
                        curr = min(curr, t-num)
                    else:
                        if t-num%t<curr:
                            ind = i
                        curr = min(curr, t-num%t)
                used.add(ind)
                if nums[ind]>t:
                    nums[ind] += curr
                else:
                    nums[ind] = t
                ans += curr
            answer = min(answer, ans)
        return answer
