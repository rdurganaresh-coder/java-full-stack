# Problem: Construct Target Array With Multiple Sums
# Approach: Construct Target Array (Backtracking)
# Source: https://leetcode.com/problems/construct-target-array-with-multiple-sums/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1354_ConstructTargetArrayWithMultipleSums_Approach1:
    def isPossible(self, target: List[int]) -> bool:
        s = sum(target)
        while True:
            maximum = max(target)
            if (maximum == 1):
                return True
            ind = target.index(maximum)
            rest = s - maximum             
            if (rest == 1):
                return True
            if (rest < 1 or rest >= maximum):                
                return False
            diff = maximum % rest 
            if (diff == 0 or diff == maximum):
                return False
            target[ind] = diff
            s = sum(target)
