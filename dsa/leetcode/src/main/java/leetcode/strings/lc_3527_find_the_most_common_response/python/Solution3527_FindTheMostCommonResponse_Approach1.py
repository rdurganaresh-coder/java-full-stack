# Problem: Find the Most Common Response
# Approach: Python Elegant & Short | HashMap
# Source: https://leetcode.com/problems/find-the-most-common-response/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3527_FindTheMostCommonResponse_Approach1:
    def findCommonResponse(self, responses: list[list[str]]) -> str:
        count = defaultdict(int)

        for daily in responses:
            for response in set(daily):
                count[response] += 1

        max_count = max(count.values())
        most_common = min(response for response, cnt in count.items() if cnt == max_count)

        return most_common
