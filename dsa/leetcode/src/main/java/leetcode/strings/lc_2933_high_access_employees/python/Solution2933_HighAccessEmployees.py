# Problem: High-Access Employees
# Approach: Damn Easy Code!! Understand Approach and Apply 
# Source: https://leetcode.com/problems/high-access-employees/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List

class Solution2933_HighAccessEmployees:
    def convertToMinutes(self, timeStr: str) -> int:
        hour = int(timeStr[:2])
        minute = int(timeStr[2:])
        return hour * 60 + minute

    def findHighAccessEmployees(self, access_times: List[List[str]]) -> List[str]:
        # Sort by employee name and then by time
        access_times.sort(key=lambda x: (x[0], x[1]))

        res = []
        i = 0
        n = len(access_times)

        while i < n:
            name = access_times[i][0]
            times = []

            j = i
            # Collect all access times for current employee
            while j < n and access_times[j][0] == name:
                times.append(self.convertToMinutes(access_times[j][1]))
                j += 1

            # Sliding window to check for 3 accesses within 60 minutes
            left = 0
            found = False
            for right in range(len(times)):
                while times[right] - times[left] >= 60:
                    left += 1
                if right - left + 1 >= 3:
                    found = True
                    break

            if found:
                res.append(name)

            i = j  # Move to the next employee group

        return res
