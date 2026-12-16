# Problem: Longest Mountain in Array
# Approach: Beats 100% | Peak Finding & Two Pointers | Java | C++ | Python
# Source: https://leetcode.com/problems/longest-mountain-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0845_LongestMountainInArray_Approach2:
    def longestMountain(self, arr: List[int]) -> int:
        n = len(arr)
        if n < 3:
            return 0

        max_len = 0
        i = 1

        # Using a while loop so we can manipulate 'i' to fast-forward
        while i < n - 1:
            # Identify a peak
            if arr[i] > arr[i - 1] and arr[i] > arr[i + 1]:
                left = i - 1
                right = i + 1

                # Expand down the left slope
                while left > 0 and arr[left] > arr[left - 1]:
                    left -= 1
                # Expand down the right slope
                while right < n - 1 and arr[right] > arr[right + 1]:
                    right += 1

                max_len = max(max_len, right - left + 1)

                # Fast-forward i to the end of the right slope
                i = right
            else:
                i += 1

        return max_len
