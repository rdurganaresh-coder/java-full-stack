# Problem: Mean of Array After Removing Some Elements
# Approach: Easy to Understand | Python3 | Beats 100%
# Source: https://leetcode.com/problems/mean-of-array-after-removing-some-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1619_MeanOfArrayAfterRemovingSomeElements:
    def trimMean(self, arr: List[int]) -> float:
        n = len(arr)
        per5 = int(0.05*n)
        arr.sort()
        arr = arr[per5:n-per5]
        return sum(arr)/(n-per5-per5)
