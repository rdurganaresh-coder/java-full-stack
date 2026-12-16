# Problem: Find Indices With Index and Value Difference I
# Approach: Python 🔥 || Brute Force 🧠 || Simple Logic 😊 || Beginner Friendly ⛳️
# Source: https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach1(object):
    def findIndices(self, nums, indexDifference, valueDifference):
        n = len(nums)
        answer = [-1, -1]

        for i in range(n):
            for j in range(n):
                if abs(i - j) >= indexDifference and abs(nums[i] - nums[j]) >= valueDifference:
                    return [i, j]

        return answer
