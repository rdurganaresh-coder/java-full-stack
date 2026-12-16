# Problem: Ways to Split Array Into Three Subarrays
# Approach: Prefix-Sum + Binary Search || Python || Clean and Simple
# Source: https://leetcode.com/problems/ways-to-split-array-into-three-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from bisect import bisect_left as _bisect_left, bisect_right as _bisect_right
from functools import partial
from itertools import accumulate

MAX = 10 ** 9 + 7


class Solution1712_WaysToSplitArrayIntoThreeSubarrays:
    def waysToSplit(self, A: list[int]) -> int:
        n = len(A)

        P = [*accumulate(A)]
        output, s = 0, P[-1]

        bisect_left, bisect_right = partial(_bisect_left, P), partial(_bisect_right, P)

        for i in range(n - 2):
            l = P[i]

            # 2l <= m + l <= (s + l) // 2
            if (lower_bound := 2 * l) > (upper_bound := (s + l) // 2):
                break

            # bisect_left -> find the smallest j1 such that, for all e in P[j1:], lower_bound <= e
            j1 = bisect_left(lower_bound, i + 1, n - 1)

            # bisect_right -> find the largest index k such that, for all e in P[:k], e <= upper_bound
            # => k is largest such that: upper_bound < P[k]
            # => upper_bound >= P[k - 1]
            k = bisect_right(upper_bound, j1, n - 1)

            j2 = k - 1

            output = (output + j2 - j1 + 1) % MAX

        return output
