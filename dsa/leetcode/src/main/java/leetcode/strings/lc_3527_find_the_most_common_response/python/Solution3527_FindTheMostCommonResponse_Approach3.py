# Problem: Find the Most Common Response
# Approach: Linear Time, Linear Memory solution
# Source: https://leetcode.com/problems/find-the-most-common-response/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3527_FindTheMostCommonResponse_Approach3:
    def findCommonResponse(self, responses: List[List[str]]) -> str:
        counter = {}

        n = len(responses)

        for i,response in enumerate(responses):

            for word in response:
                if word not in counter:
                    counter[word] = (1,i)
                else:
                    count, last_index = counter[word]
                    if i != last_index:
                        counter[word] = (count + 1, i)


        return min(counter.keys(), key = lambda x: (-counter[x][0], x))
