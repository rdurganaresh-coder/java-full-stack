# Problem: Find Positive Integer Solution for a Given Equation
# Approach: python3
# Source: https://leetcode.com/problems/find-positive-integer-solution-for-a-given-equation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


"""
   This is the custom function interface.
   You should not implement it, or speculate about its implementation
   class CustomFunction:
       # Returns f(x, y) for any given positive integers x and y.
       # Note that f(x, y) is increasing with respect to both x and y.
       # i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
       def f(self, x, y):

"""
class Solution1237_FindPositiveIntegerSolutionForAGivenEquation:
    def findSolution(self, customfunction: 'CustomFunction', z: int) -> List[Listint]:
        x, y = 1, z
        pairs = []

        while x<=z and y>0:
            cf = customfunction.f(x,y)
            if cf==z:
                pairs.append([x,y])
                x, y = x+1, y-1
            elif cf > z:
                y -= 1
            else:
                x += 1
        return pairs
