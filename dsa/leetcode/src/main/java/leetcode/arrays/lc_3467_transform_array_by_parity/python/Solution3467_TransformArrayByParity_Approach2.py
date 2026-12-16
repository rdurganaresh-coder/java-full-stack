# Problem: Transform Array by Parity
# Approach: Python Elegant & Short | O(n) | Count vs Sort
# Source: https://leetcode.com/problems/transform-array-by-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3467_TransformArrayByParity_Approach2:
    def transformArray(self, nums: list[int]) -> list[int]:
        return sorted(num & 1 for num in nums)
