# Problem: Convert Integer to the Sum of Two No-Zero Integers
# Approach: ✅ Simple & Clean | 📘 Easy Explanation | 🚀 Beats 100% | 🌱 Beginner-Friendly
# Source: https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2(object):
    def getNoZeroIntegers(self, n):
        def check(x):
            return '0' not in str(x)

        for i in range(1, n):
            j = n - i
            if check(i) and check(j):
                return [i, j]
