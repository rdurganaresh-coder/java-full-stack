# Problem: Convert the Temperature
# Approach: Beginner Friendly 📚|| Concise Code💡|| O(1) || 2 liner + 1 liner
# Source: https://leetcode.com/problems/convert-the-temperature/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2469_ConvertTheTemperature_Approach3:
    def convertTemperature(self, celsius):
        kelvin, fahrenheit = celsius + 273.15, celsius * 1.80 + 32.00 
        return kelvin, fahrenheit
