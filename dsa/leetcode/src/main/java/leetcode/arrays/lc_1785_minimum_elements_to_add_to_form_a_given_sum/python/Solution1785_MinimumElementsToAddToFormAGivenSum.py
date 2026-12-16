# Problem: Minimum Elements to Add to Form a Given Sum
# Approach: One liner code with easy explanation 💡📄😌
# Source: https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1785_MinimumElementsToAddToFormAGivenSum:
    def minElements(self, nums: List[int], limit: int, goal: int) -> int:
        return math.ceil(abs(sum(nums) - goal) / limit)
