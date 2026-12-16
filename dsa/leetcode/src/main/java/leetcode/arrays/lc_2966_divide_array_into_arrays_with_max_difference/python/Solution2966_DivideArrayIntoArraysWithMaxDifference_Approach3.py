# Problem: Divide Array Into Arrays With Max Difference
# Approach: Counting Sort with time O(n+m) vs Sort->1-liner||74ms Beats 100%
# Source: https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3:
    def divideArray(self, nums: List[int], k: int) -> List[List[int]]:
        return (n:=sorted(nums)) and ([] if any(n[3*i+2]-n[3*i]>k for i in range(len(n)//3)) else [n[3*i:3*i+3] for i in range(len(n)//3)])
