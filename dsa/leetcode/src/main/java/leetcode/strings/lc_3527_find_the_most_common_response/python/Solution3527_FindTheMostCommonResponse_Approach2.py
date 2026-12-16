# Problem: Find the Most Common Response
# Approach: Count with HashMap | C++, Python
# Source: https://leetcode.com/problems/find-the-most-common-response/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3527_FindTheMostCommonResponse_Approach2:
    def findCommonResponse(self, responses: List[List[str]]) -> str:
        count = Counter(word for r in responses for word in set(r))
        max_freq = max(count.values())
        return min(word for word, freq in count.items() if freq == max_freq)
