# Problem: Find the Smallest Divisor Given a Threshold
# Approach: Understanding The Optimal Way 🚀✅| JAVA 🍵| PYTHON🐍 | C++ ©️| JAVASCRIPT
# Source: https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach2:
    def smallestDivisor(self, nums: List[int], threshold: int) -> int:
        max_num = max(nums)
        low, high = 1, max_num

        while low <= high:
            mid = (low + high) // 2
            total = 0
            for num in nums:
                total += (num + mid - 1) // mid  # Ceiling division
                if total > threshold:
                    break
            if total <= threshold:
                high = mid - 1
            else:
                low = mid + 1

        return low
