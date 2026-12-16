# Problem: Earliest Second to Mark Indices II
# Approach: Python hard
# Source: https://leetcode.com/problems/earliest-second-to-mark-indices-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3049_EarliestSecondToMarkIndicesIi:
    def earliestSecondToMarkIndices(self, nums: List[int], changeIndices: List[int]) -> int:
        '''
        N, M <= 5000

        0 <= nums[i] <= 10 **9

        change indices 1 indexed

        want to know the earliest second in [1, m] that all indices in nums cant be marked

        binary search

        -1 is impossible

        we want to mark all indices

        options:
        change any index to index - 1

        set nums[changeIndices[s]] to 0 (we always want to do this)

        mark an index

        do nothing


        '''
        N = len(nums)
        M = len(changeIndices)
        for i in range(M): 
            changeIndices[i] -= 1



        def good(target):


            total = N

            seen = [None] * N

            lookup = {}

            for i in range(target):
                index = changeIndices[i]
                if seen[index] != None or nums[index] == 0:
                    continue

                seen[index] = 1
                lookup[i] = index

            # print(target, seen)
            free = 0
            h = []
            # print(lookup)


            for i in range(target - 1, -1, -1):
                if i not in lookup:
                    free += 1
                    continue

                index = lookup[i]
                x = nums[index]

                heapq.heappush(h, (x, index))
                if free > 0:
                    free -= 1
                else:
                    _, index = heapq.heappop(h)
                    seen[index] = None
                    free += 1

            # print(target, seen)
            # print(h)
            # print(seen)

            # print(total)
            total += len(h)
            for i in range(N):
                if seen[i] == 1:
                    continue
                total += nums[i]
            # print(total)
            # print()

            return total <= target





        l, r = 0, M

        if not good(M):
            return -1

        best = M - 1

        while l <= r:
            mid = (l + r) // 2
            if good(mid):
                best = mid
                r = mid - 1
            else:
                l = mid + 1

        return best
