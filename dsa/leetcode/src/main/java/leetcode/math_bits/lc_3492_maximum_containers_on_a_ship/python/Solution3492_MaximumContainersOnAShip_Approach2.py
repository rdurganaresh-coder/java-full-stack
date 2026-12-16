# Problem: Maximum Containers on a Ship
# Approach: Easy & Detailed Solution✅ |TC: O(1) 🔥 | Step - By - Step Explain 🚀 | C++ | Java | Py | Js  
# Source: https://leetcode.com/problems/maximum-containers-on-a-ship/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3492_MaximumContainersOnAShip_Approach2:
    def maxContainers(self, n: int, w: int, maxWeight: int) -> int:
        # Calculate the total number of containers that can be placed on the desk
        desk = n * n  
        ans = 0  # Variable to store the maximum number of containers that can be supported

        # Iterate from the maximum possible number of containers down to 0
        for i in range(desk, -1, -1):
            # Check if the total weight of 'desk' containers is within the maximum weight limit
            if desk * w <= maxWeight:
                ans = desk  # If valid, store the answer
                break  # Exit the loop as we've found the maximum possible containers
            else:
                desk -= 1  # If weight exceeds maxWeight, reduce the number of containers and check again

        return ans  # Return the maximum number of containers that can be supported
