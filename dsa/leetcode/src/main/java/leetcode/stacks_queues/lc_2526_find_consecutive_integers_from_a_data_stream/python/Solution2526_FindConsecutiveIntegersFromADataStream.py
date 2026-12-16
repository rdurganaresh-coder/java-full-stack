# Problem: Find Consecutive Integers from a Data Stream
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/find-consecutive-integers-from-a-data-stream/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class DataStream:

    def __init__(self, value: int, k: int):
        self.v = value
        self.k = k
        self.cnt = 0

    def consec(self, num: int) -> bool:
        self.cnt = self.cnt + 1 if num == self.v else 0
        return self.cnt >= self.k
