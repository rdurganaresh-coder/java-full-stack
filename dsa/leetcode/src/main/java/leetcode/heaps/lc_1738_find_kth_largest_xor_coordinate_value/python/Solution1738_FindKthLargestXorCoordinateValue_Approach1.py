# Problem: Find Kth Largest XOR Coordinate Value
# Approach: ✅ Numpy is All You Need | One Line | Beats 100%
# Source: https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import numpy as np

class Solution1738_FindKthLargestXorCoordinateValue_Approach1:
    def kthLargestValue(self, matrix: List[List[int]], k: int) -> int:
        return int(np.partition(
            np.bitwise_xor.accumulate(np.bitwise_xor.accumulate(matrix, axis=0), axis=1),
            -k, axis=None
        )[-k])
