# Problem: Check If N and Its Double Exist
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/check-if-n-and-its-double-exist/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1346_CheckIfNAndItsDoubleExist_Approach1:
    def checkIfExist(self, arr: List[int]) -> bool:
        # Step 1: Iterate through all pairs of indices
        for i in range(len(arr)):
            for j in range(len(arr)):
                # Step 2: Check the conditions
                if i != j and arr[i] == 2 * arr[j]:
                    return True
        # No valid pair found
        return False
