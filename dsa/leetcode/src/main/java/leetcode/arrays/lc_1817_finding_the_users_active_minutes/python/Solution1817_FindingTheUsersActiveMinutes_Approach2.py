# Problem: Finding the Users Active Minutes
# Approach: HashMap + HashSet | Easy Explanation | O(n)
# Source: https://leetcode.com/problems/finding-the-users-active-minutes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class Solution1817_FindingTheUsersActiveMinutes_Approach2:
    def findingUsersActiveMinutes(self, logs: List[List[int]], k: int) -> List[int]:
        mp = defaultdict(set)

        for user, minute in logs:
            mp[user].add(minute)

        ans = [0] * k

        for minutes in mp.values():
            ans[len(minutes) - 1] += 1

        return ans
