# Problem: Next Greater Element IV
# Approach: [ Easy Solution Python ] || Using two stacks
# Source: https://leetcode.com/problems/next-greater-element-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2454_NextGreaterElementIv_Approach3:
    def secondGreaterElement(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [-1] * n
        s1,s2,temp = [],[],[]

        for i,num in enumerate(nums):
            while s2 and nums[s2[-1]] < num:
                res[s2.pop()] = num

            while s1 and nums[s1[-1]] < num:
                temp.append(s1.pop())

            while temp:
                s2.append(temp.pop())
            s1.append(i)
        return res
