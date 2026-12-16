# Problem: Convert the Temperature
# Approach: 2469. Convert the Temperature, Time complexity: O(1), Space complexity: O(1)
# Source: https://leetcode.com/problems/convert-the-temperature/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2469_ConvertTheTemperature_Approach2:
    def convertTemperature(self, celsius):
        return [celsius + 273.15, celsius * 1.80 + 32.00]
