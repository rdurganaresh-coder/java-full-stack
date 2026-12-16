# Problem: Finding the Users Active Minutes
# Approach: Easy Hashset & Hashmap solution: O(n) Time & Space
# Source: https://leetcode.com/problems/finding-the-users-active-minutes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1817_FindingTheUsersActiveMinutes_Approach1:
    def findingUsersActiveMinutes(self, logs: List[List[int]], k: int) -> List[int]:
        # Returns an array where array[i] has the number of users whose UAM equals that i
        # Array will always be returned with size k, from 1 to k
        if not logs:
            return [0] * k

        res = [0] * k
        # Approach: a dictionary with value of set
        # res = [0, 0, 0, 0, 0]
        # [[0, 5], [1, 2], [0, 2], [0, 5], [1,3]], k = 5
        # Hashmap of key (ID - [active minutes (unique)]) == (int - set)
        # => { 0: [2, 5], 1: [2, 3] }
        # Iterate this hashmap: res[len(hashmap[key])] += 1
        users_active_map = defaultdict(set)
        for user_id, active_minute in logs:
            users_active_map[user_id].add(active_minute)

        for user_id, minute_list in users_active_map.items():
            res[len(minute_list) - 1] += 1
        return res
