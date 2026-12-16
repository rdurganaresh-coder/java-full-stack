# Problem: H-Index
# Approach: ✅ Simplest Soution [100%] | Python, C++, Java, JavaScript
# Source: https://leetcode.com/problems/h-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0274_HIndex_Approach2:
    def hIndex(self, citations: List[int]) -> int:

        citations = sorted(citations)
        h_index = 0
        for i in range(len(citations)-1, -1, -1): 

            if citations[i] > h_index: 
                h_index += 1

        return h_index
