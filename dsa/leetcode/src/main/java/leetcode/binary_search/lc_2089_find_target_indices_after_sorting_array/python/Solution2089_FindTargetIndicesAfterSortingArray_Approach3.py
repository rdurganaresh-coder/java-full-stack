# Problem: Find Target Indices After Sorting Array
# Approach: ✅ Bisect Without Sorting | Count < and <= | O(n) Explained | 1 Line
# Source: https://leetcode.com/problems/find-target-indices-after-sorting-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2089_FindTargetIndicesAfterSortingArray_Approach3:
    def targetIndices(self, nums: List[int], target: int) -> List[int]:
        left = sum(x < target for x in nums)  # bisect_left: the values that come before the targets
        right = sum(x <= target for x in nums)  # bisect_right: the values up to the last target
        return list(range(left, right))
