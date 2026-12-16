# Problem: Set Mismatch
# Approach: Python 3  ||   3 lines, sets   ||  T/S: 99% / 39%
# Source: https://leetcode.com/problems/set-mismatch/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0645_SetMismatch:
    def findErrorNums(self, nums: list[int]) -> list[int]:

        n, a, b = len(nums), sum(nums), sum(set(nums))

        s = n*(n+1)//2

        return [a-b, s-b]
