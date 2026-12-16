# Problem: Closest Room
# Approach: Python (Simple SortedList)
# Source: https://leetcode.com/problems/closest-room/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1847_ClosestRoom_Approach2:
    def closestRoom(self, rooms, queries):
        n, q = len(rooms), len(queries)

        result = [-1]*q 

        m_queries = sorted([(m,p,i) for i,(p,m) in enumerate(queries)])[::-1]

        rooms.sort(key = lambda x: -x[1])

        res = SortedList()

        i = 0

        for j in range(q):
            while i < len(rooms) and rooms[i][1] >= m_queries[j][0]:
                res.add(rooms[i][0])
                i += 1

            idx = res.bisect_left(m_queries[j][1])

            if idx < len(res):
                result[m_queries[j][2]] = res[idx]
            elif idx > 0 and idx == len(res):
                result[m_queries[j][2]] = res[idx-1]

            if idx > 0 and idx != len(res) and abs(res[idx-1]-m_queries[j][1]) <= abs(res[idx]-m_queries[j][1]):
                result[m_queries[j][2]] = res[idx-1]

        return result
