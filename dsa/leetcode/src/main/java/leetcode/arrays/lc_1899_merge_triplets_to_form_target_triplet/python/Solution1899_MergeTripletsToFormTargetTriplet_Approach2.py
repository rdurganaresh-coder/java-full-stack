# Problem: Merge Triplets to Form Target Triplet
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/merge-triplets-to-form-target-triplet/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1899_MergeTripletsToFormTargetTriplet_Approach2:
    def mergeTriplets(self, triplets: List[List[int]], target: List[int]) -> bool:
        good = set()

        for t in triplets:
            if t[0] > target[0] or t[1] > target[1] or t[2] > target[2]:
                continue
            for i, v in enumerate(t):
                if v == target[i]:
                    good.add(i)
        return len(good) == 3
