# Problem: Count Equal and Divisible Pairs in an Array
# Approach: 🔥BEATS 💯%🎯 | 2 : Approach |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART
# Source: https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach2:
    def countPairs(self, nums: List[int], k: int) -> int:
        count = 0
        n = len(nums)

        for i in range(n - 1):
            for j in range(i + 1, n):
                if nums[i] == nums[j] and (i * j) % k == 0:
                    count += 1

        return count
