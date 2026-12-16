# Problem: Minimum Operations to Convert Number
# Approach: BFS
# Source: https://leetcode.com/problems/minimum-operations-to-convert-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
class Solution2059_MinimumOperationsToConvertNumber:
    def minimumOperations(self, nums: List[int], start: int, goal: int) -> int:
        n = len(nums)
        max_ = 1001
        DP = [-1] * max_       
        DP[start] = 0


        queue = deque([start])


        while queue:
            u = queue.popleft()

            for num in nums:

                results = [u - num, u + num, u ^ num]

                for result in results:
                    if result == goal:
                        return DP[u] + 1
                    elif 0 <= result < max_ and DP[result] == -1:
                        DP[result] = DP[u] + 1
                        queue.append(result)

        return -1
