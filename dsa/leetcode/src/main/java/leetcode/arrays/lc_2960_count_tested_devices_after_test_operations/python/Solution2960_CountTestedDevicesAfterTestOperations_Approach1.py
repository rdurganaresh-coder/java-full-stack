# Problem: Count Tested Devices After Test Operations
# Approach: Simplest solution using python
# Source: https://leetcode.com/problems/count-tested-devices-after-test-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2960_CountTestedDevicesAfterTestOperations_Approach1:
    def countTestedDevices(self, batteryPercentages: List[int]) -> int:
        res = 0
        count = 0
        for i in range(len(batteryPercentages)):
            if batteryPercentages[i] - count > 0:
                res += 1
                count += 1
        return res
