# Problem: Find the Number of Copy Arrays
# Approach: ✅EASY 100% BEATS🔥||💡EXPLAIN FOR BEGINNERS || 🌟JAVA | 🌟C++ | 🌟C | 🌟Python | 🌟Python3
# Source: https://leetcode.com/problems/find-the-number-of-copy-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3468_FindTheNumberOfCopyArrays_Approach3:
    def countArrays(self, org, bnds):
        n = len(org)

        # Initialize left and right bounds with first element's bounds
        left, right = bnds[0][0], bnds[0][1]

        # Iterate over the array to adjust bounds
        for i in range(1, n):
            diff = org[i] - org[0]  # Compute difference with original[0]

            # Update left and right bounds based on constraints
            left = max(left, bnds[i][0] - diff)
            right = min(right, bnds[i][1] - diff)

        # Return count of valid arrays
        return max(0, right - left + 1)
