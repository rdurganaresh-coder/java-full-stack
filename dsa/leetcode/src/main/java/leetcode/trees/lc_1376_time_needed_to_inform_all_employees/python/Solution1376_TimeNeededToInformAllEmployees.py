# Problem: Time Needed to Inform All Employees
# Approach: BFS Solution Made Easy
# Source: https://leetcode.com/problems/time-needed-to-inform-all-employees/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict, deque

class Solution1376_TimeNeededToInformAllEmployees:
    def numOfMinutes(self, n: int, headID: int, manager: List[int], informTime: List[int]) -> int:
        # convert list to graph with children
        manager_to_subordinates = defaultdict(list)
        for employee, manager_id in enumerate(manager):
            if employee != headID:
                manager_to_subordinates[manager_id].append(employee)

        # Step 2: Perform BFS
        queue = deque([(headID, 0)])  # (current_employee, time_taken_so_far)
        max_time = 0

        while queue:
            current, time_so_far = queue.popleft()
            # check if the sum is bigger (if we get to a leaf we skip the for loop)
            max_time = max(max_time, time_so_far)

            for child in manager_to_subordinates[current]:
                queue.append((child, time_so_far + informTime[current]))

        return max_time
