# Problem: Friends Of Appropriate Ages
# Approach: Python3 | Binary Search + Sorting 🔥🔥🔥
# Source: https://leetcode.com/problems/friends-of-appropriate-ages/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0825_FriendsOfAppropriateAges_Approach2:
    def numFriendRequests(self, ages: List[int]) -> int:
        ages.sort()
        res = 0
        for i in range(len(ages)):
            if ages[i] <= 14:
                continue
            lowest_valid = ages[i] // 2 + 7
            low = self.bisect_left(ages, lowest_valid+1)
            high = self.bisect_right(ages, ages[i])
            res += high - low - 1
        return res

    def bisect_left(self, arr, target):
        left, right = 0, len(arr)
        while left < right:
            mid = (left+right) // 2
            if arr[mid] < target:
                left = mid + 1
            else:
                right = mid
        return left

    def bisect_right(self, arr, target):
        left, right = 0, len(arr)
        while left < right:
            mid = (left+right) // 2
            if arr[mid] <= target:
                left = mid + 1
            else:
                right = mid
        return left
