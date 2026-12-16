# Problem: Replace Non-Coprime Numbers in Array
# Approach: lcm+ stack-> reuse  nums|Beats 100%
# Source: https://leetcode.com/problems/replace-non-coprime-numbers-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3:
    def replaceNonCoprimes(self, nums: List[int]) -> List[int]:
        top=-1
        for x in nums:
            cur=x
            while top!=-1:
                g=gcd(nums[top], cur)
                if g==1: break
                cur=nums[top]//g*cur
                top-=1
            top+=1
            nums[top]=cur
        return nums[:top+1]
