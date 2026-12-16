# Problem: Make a Square with the Same Color
# Approach: Simple Python Code-->100%
# Source: https://leetcode.com/problems/make-a-square-with-the-same-color/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3127_MakeASquareWithTheSameColor:
    def canMakeSquare(self, grid: List[List[str]]) -> bool:
        for i in range(len(grid)-1):
            a=[]
            a1=[]
            for j in range(2):
                a.append(grid[i][j])
                a.append(grid[i][j+1])
                a1.append(grid[i+1][j])
                a1.append(grid[i+1][j+1])
                if len(set(a))==1 and len(set(a1))==2 or len(set(a))==2 and len(set(a1))==1 or len(set(a+a1))==1 :
                    return True
                else:
                    a=[]
                    a1=[]

        return False
