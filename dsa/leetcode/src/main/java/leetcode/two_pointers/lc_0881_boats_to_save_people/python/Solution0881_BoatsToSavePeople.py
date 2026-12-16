# Problem: Boats to Save People
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/boats-to-save-people/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0881_BoatsToSavePeople(object):
    def numRescueBoats(self, people: list[int], limit: int) -> int:
        people.sort()
        right = len(people) - 1
        left = res = 0
        while left <= right:
            if people[left] + people[right] <= limit:
                left += 1
            right -= 1
            res += 1
        return res
