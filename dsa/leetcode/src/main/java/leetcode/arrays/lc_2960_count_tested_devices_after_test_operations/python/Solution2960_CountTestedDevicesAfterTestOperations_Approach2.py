# Problem: Count Tested Devices After Test Operations
# Approach: ✅ One Line
# Source: https://leetcode.com/problems/count-tested-devices-after-test-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2960_CountTestedDevicesAfterTestOperations_Approach2:
    def countTestedDevices(self, batteryPercentages: List[int]) -> int:
        return reduce(lambda tested, battery: tested + (battery > tested), batteryPercentages, 0)
