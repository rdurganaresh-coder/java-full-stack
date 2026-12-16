# Problem: Shortest Subarray to be Removed to Make Array Sorted
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2:
    def findLengthOfShortestSubarray(self, arr: List[int]) -> int:
        right = len(arr) - 1
        while right > 0 and arr[right] >= arr[right - 1]:
            right -= 1

        ans = right
        left = 0
        while left < right and (left == 0 or arr[left - 1] <= arr[left]):
            # find next valid number after arr[left]
            while right < len(arr) and arr[left] > arr[right]:
                right += 1
            # save length of removed subarray
            ans = min(ans, right - left - 1)
            left += 1
        return ans
