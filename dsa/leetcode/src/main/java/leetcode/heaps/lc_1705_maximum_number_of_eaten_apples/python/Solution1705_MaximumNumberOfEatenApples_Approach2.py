# Problem: Maximum Number of Eaten Apples
# Approach: Efficient and Scalable Approach | Beats 96% in Memory |
# Source: https://leetcode.com/problems/maximum-number-of-eaten-apples/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1705_MaximumNumberOfEatenApples_Approach2:
    def eatenApples(self, apples: List[int], days: List[int]) -> int:
        n = len(apples)
        heap : List[Tuple[int,int]] = []
        ans,day =0,0

        while day < n or heap:

            # If fresh apples appear today,add to heap
            if day < n and apples[day] > 0:
                expire = days[day] + day - 1
                heapq.heappush(heap,(expire, apples[day]))

            # Remove Rotten Apples
            while heap and heap[0][0] < day:
                heapq.heappop(heap)

            if heap:
                expire, cnt = heapq.heappop(heap)
                cnt -= 1
                ans += 1

                if cnt > 0 and expire > day:
                    heapq.heappush(heap,(expire,cnt))

            day += 1

        return ans
