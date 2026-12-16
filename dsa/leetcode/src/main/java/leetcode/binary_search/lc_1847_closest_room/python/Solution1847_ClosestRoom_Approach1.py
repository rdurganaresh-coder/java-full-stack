# Problem: Closest Room
# Approach: [py3] process in sorted room size through conditional removals
# Source: https://leetcode.com/problems/closest-room/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


INF = 10 ** 8
class Solution1847_ClosestRoom_Approach1:
    def closestRoom(self, rooms: List[List[int]], queries: List[List[int]]) -> List[int]:
        Q = len(queries)
        heap = []
        sorted_room_ids = SortedList()
        for room_id, room_sz in rooms:
            heappush(heap, (room_sz, room_id))
            sorted_room_ids.add((room_id, room_sz))
        sorted_queries = sorted((min_room_size, preferred_id, index) for index, (preferred_id, min_room_size) in enumerate(queries))
        queries_results = [0] * Q
        for min_room_size, preferred_id, index in sorted_queries:
            while heap and heap[0][0] < min_room_size:
                room_sz, room_id = heappop(heap)
                sorted_room_ids.remove((room_id, room_sz))
            ind = sorted_room_ids.bisect_left((preferred_id, -1))
            left = sorted_room_ids[ind - 1][0] if ind else INF
            right = sorted_room_ids[ind][0] if ind < len(sorted_room_ids) else INF
            result = left if abs(preferred_id - left) <= abs(preferred_id - right) else right
            queries_results[index] = result if result != INF else -1
        return queries_results
