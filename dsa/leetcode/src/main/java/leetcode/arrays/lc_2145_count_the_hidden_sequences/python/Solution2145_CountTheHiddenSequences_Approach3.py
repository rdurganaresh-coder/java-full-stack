# Problem: Count the Hidden Sequences
# Approach: ✅ Python |  one line uwu
# Source: https://leetcode.com/problems/count-the-hidden-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2145_CountTheHiddenSequences_Approach3(object):
    def numberOfArrays(self, differences, lower, upper):
        return max(0, upper - lower - max((s := 0, *[s := s + x for x in differences])) + min((s := 0, *[s := s + x for x in differences])) + 1)
