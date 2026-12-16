# Problem: Power of Three
# Approach: Easy N%n==0 vs 1-liner||beats 100%
# Source: https://leetcode.com/problems/power-of-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0326_PowerOfThree_Approach3:
    def isPowerOfThree(self, n: int) -> bool:
        e=log(1<<31)/log(3)//1
        N=pow(3, e)
        return n>0 and N%n==0
