# Problem: Minimum Number of Operations to Make Elements in Array Distinct
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach3:
    def minimumOperations(self, nums: List[int]) -> int:
        from collections import Counter
        freq = Counter(nums)

        def is_distinct():
            return all(v <= 1 for v in freq.values())

        if is_distinct():
            return 0

        k = 0
        while nums:
            if len(nums) < 3:
                return k + 1

            for i in range(3):
                freq[nums[i]] -= 1
                if freq[nums[i]] == 0:
                    del freq[nums[i]]
            nums = nums[3:]
            k += 1
            if is_distinct():
                return k

        return k
