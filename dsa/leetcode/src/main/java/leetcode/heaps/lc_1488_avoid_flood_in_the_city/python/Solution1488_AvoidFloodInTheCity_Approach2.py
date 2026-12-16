# Problem: Avoid Flood in The City
# Approach: 100% - [Medium Problem with Easy Approach ] with 5 Languages | C++ | Python3 | Java | JS | TS 
# Source: https://leetcode.com/problems/avoid-flood-in-the-city/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1488_AvoidFloodInTheCity_Approach2:
    def avoidFlood(self, rains: List[int]) -> List[int]:
        last = {}
        q = deque()
        res = []
        for i, lake in enumerate(rains):
            if lake:
                if lake in last:
                    for j in q:
                        if j > last[lake]:
                            res[j] = lake
                            q.remove(j)
                            break
                    else:
                        return []
                res.append(-1)
                last[lake] = i
            else:
                res.append(1)
                q.append(i)
        return res
