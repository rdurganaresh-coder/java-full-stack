# Problem: 3Sum Closest
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/3sum-closest/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0016_Problem3sumClosest_Approach3:
    def threeSumClosest(self, nums: List[int], target: int) -> int:

        nums.sort()
        best = float('inf')
        
        for i in range(len(nums) - 2):
            
            val = nums[i]
            left = i + 1
            right = len(nums) - 1
            
            while left < right:
                
                currentGap = abs(target - (val + nums[left] + nums[right]))
                
                if abs(best - target) > currentGap:
                    best = val + nums[left] + nums[right]
                if val + nums[left] + nums[right] < target:
                    left += 1
                elif val + nums[left] + nums[right] > target:
                    right -= 1
                else: #closest it can get 
                    return target                
                
        return best
