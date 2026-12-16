# Problem: Iterator for Combination
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/iterator-for-combination/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class CombinationIterator:
    def __init__(self, *q):
        self.next,self.hasNext=(b:=[*map(''.join,combinations(*q))][::-1]).pop,lambda:bool(b)
