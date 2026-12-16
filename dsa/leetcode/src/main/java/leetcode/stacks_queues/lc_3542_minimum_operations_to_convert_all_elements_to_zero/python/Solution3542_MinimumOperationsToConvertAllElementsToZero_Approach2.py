# Problem: Minimum Operations to Convert All Elements to Zero
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
# Source: https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach2:
    def minOperations(self, nums):
        stack = [0] * (len(nums) + 1)
        top = 0
        ans = 0
        for num in nums:
            while stack[top] > num:
                top -= 1
                ans += 1
            if stack[top] != num:
                top += 1
                stack[top] = num
        return ans + top
