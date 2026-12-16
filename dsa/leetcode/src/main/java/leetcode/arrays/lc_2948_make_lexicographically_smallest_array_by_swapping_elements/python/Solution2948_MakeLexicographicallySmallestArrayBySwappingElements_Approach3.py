# Problem: Make Lexicographically Smallest Array by Swapping Elements
# Approach: [C++, Java, Python] Step by Step Thinking with Images | Subsequence Sort
# Source: https://leetcode.com/problems/make-lexicographically-smallest-array-by-swapping-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3:
    def lexicographicallySmallestArray(self, nums: List[int], limit: int) -> List[int]:
        n = len(nums)
        nums2, indices, result = sorted([(nums[i], i) for i in range(n)]), [], [0] * n
        for i in range(n):
            if i == 0 or nums2[i][0] - nums2[i - 1][0] > limit:
                indices.append([])
            indices[-1].append(nums2[i][1])
        for index in indices: # index is one set of sortable numbers
            sortedIndex = sorted(index)
            for j in range(len(index)):
                result[sortedIndex[j]] = nums[index[j]]
        return result
