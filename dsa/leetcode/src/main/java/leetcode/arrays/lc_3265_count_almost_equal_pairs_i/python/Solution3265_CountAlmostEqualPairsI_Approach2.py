# Problem: Count Almost Equal Pairs I
# Approach: If you want to understand, then check this solution 
# Source: https://leetcode.com/problems/count-almost-equal-pairs-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List
class Solution3265_CountAlmostEqualPairsI_Approach2:
    def countPairs(self, nums: List[int]) -> int:
        def check(x, y):
            if x == y:
                return True

            sx = list(str(x))
            sy = list(str(y))

            for i in range(len(sx)):
                for j in range(i, len(sx)):
                    temp = sx[:]
                    temp[i], temp[j] = temp[j], temp[i]

                    if int("".join(temp)) == y:
                        return True

            for i in range(len(sy)):
                for j in range(i, len(sy)):
                    temp = sy[:]
                    temp[i], temp[j] = temp[j], temp[i]

                    if int("".join(temp)) == x:
                        return True

            return False

        count = 0
        n = len(nums)

        for i in range(n):
            for j in range(i + 1, n):
                if check(nums[i], nums[j]):
                    count += 1

        return count
