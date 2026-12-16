# Problem: Employee Importance
# Approach: Python 🔥 || BFS Traversal 🧠 || HashMap Lookup 😊 || Beginner Friendly ⛳️
# Source: https://leetcode.com/problems/employee-importance/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0690_EmployeeImportance_Approach2(object):
    def getImportance(self, employees, id):

        # Map employee id to employee object
        emp_map = {emp.id: emp for emp in employees}

        queue = [id]
        total = 0

        while queue:
            emp_id = queue.pop(0)
            emp = emp_map[emp_id]

            total += emp.importance

            for sub in emp.subordinates:
                queue.append(sub)

        return total
