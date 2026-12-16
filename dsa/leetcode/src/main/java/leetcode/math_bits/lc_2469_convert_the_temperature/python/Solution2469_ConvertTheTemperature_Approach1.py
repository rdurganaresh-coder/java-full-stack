# Problem: Convert the Temperature
# Approach: Beats 100% 💯 | Clean & Simple ✨ | Easy Explanation 🧠 | Efficient ⚡
# Source: https://leetcode.com/problems/convert-the-temperature/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2469_ConvertTheTemperature_Approach1(object):
    def convertTemperature(self, celsius):
        Kelvin = celsius + 273.15
        Fahrenheit = celsius * 1.80 + 32.00
        return [Kelvin, Fahrenheit]
