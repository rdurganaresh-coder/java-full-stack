# Problem: Minimum Operations to Make Array Values Equal to K
# Approach: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART
# Source: https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3:
    def minOperations(self, nums: List[int], k: int) -> int:
        nums.sort()
        count_k = 0
        greater = 0
        last_greater = None
        smaller_exist = False

        for num in nums:
            if num == k:
                count_k += 1
            elif num > k:
                if num != last_greater:
                    last_greater = num
                    greater += 1
            else:
                smaller_exist = True

        if count_k == len(nums):
            return 0
        if smaller_exist:
            return -1
        return greater
