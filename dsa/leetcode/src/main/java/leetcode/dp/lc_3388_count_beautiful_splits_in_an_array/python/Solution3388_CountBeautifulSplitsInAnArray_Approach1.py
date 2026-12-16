# Problem: Count Beautiful Splits in an Array
# Approach: ✅ Simple O(n^2) with prefix hashes explained
# Source: https://leetcode.com/problems/count-beautiful-splits-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3388_CountBeautifulSplitsInAnArray_Approach1:
    def beautifulSplits(self, nums: List[int]) -> int:
        n = len(nums)

        result = 0
        for i in range(1, n):
            for j in range(i + 1, n):
                # nums1 = [0, i) => len(nums1) = i
                # nums2 = [i, j) => len(nums2) = j - i
                # nums3 = [j, n) => len(nums3) = n - j

                p1 = (j >= 2 * i and all(nums[k] == nums[i + k] for k in range(i)))
                if p1:
                    result += 1
                    continue

                p2 = (j - i <= n - j and all(nums[i + k] == nums[j + k] for k in range(j - i)))
                if p2:
                    result += 1
                    continue

        return result
