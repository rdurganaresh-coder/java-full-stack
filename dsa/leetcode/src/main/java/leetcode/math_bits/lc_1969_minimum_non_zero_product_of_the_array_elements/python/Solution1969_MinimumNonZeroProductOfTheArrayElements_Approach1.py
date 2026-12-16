# Problem: Minimum Non-Zero Product of the Array Elements
# Approach: first
# Source: https://leetcode.com/problems/minimum-non-zero-product-of-the-array-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach1:
    def minNonZeroProduct(self, p):
        return (pow(2**p -2, 2**(p-1) - 1, 10**9 + 7) * (2**p - 1)) % (10**9 + 7)
