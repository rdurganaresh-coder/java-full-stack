# Problem: Count Odd Numbers in an Interval Range
# Approach: Question is easy, don't downvote intentionally
# Source: https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1523_CountOddNumbersInAnIntervalRange_Approach2:
    def countOdds(self, low: int, high: int) -> int:
        return (high+(high&1)-low+(low&1))>>1
