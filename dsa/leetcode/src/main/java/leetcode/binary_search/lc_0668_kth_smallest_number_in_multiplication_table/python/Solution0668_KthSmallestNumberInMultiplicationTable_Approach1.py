# Problem: Kth Smallest Number in Multiplication Table
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0668_KthSmallestNumberInMultiplicationTable_Approach1(object):
    def findKthNumber(self, m, n, k):
        table = [i*j for i in range(1, m+1) for j in range(1, n+1)]
        table.sort()
        return table[k-1]
