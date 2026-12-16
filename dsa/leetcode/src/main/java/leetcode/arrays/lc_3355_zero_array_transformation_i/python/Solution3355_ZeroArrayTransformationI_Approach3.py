# Problem: Zero Array Transformation I
# Approach: 📌✅DIFF-ARR 🧩| EASY-CLEAN SOLUTION💌🌀SUPER IN-DEPTH EXPLANATION🌃💯BEATS 100⚡🍨【C++/Py3/Java/JS】
# Source: https://leetcode.com/problems/zero-array-transformation-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3355_ZeroArrayTransformationI_Approach3:
    def isZeroArray(self, nums: List[int], queries: List[List[int]]) -> bool:
        n = len(nums)
        diff = [0] * (n + 1)
        for li, ri in queries:
            diff[li] -= 1
            if ri + 1 < n:
                diff[ri + 1] += 1
        sum_val = 0
        for i in range(n):
            sum_val += diff[i]
            if nums[i] > -sum_val:
                return False
        return True
