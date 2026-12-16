# Problem: Replace Elements with Greatest Element on Right Side
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1299_ReplaceElementsWithGreatestElementOnRightSide:
    def replaceElements(self, arr: List[int]) -> List[int]:
        rightMax = -1
        for i in range(len(arr) -1, -1, -1):
            newMax = max(rightMax, arr[i])
            arr[i] = rightMax
            rightMax = newMax
        return arr
