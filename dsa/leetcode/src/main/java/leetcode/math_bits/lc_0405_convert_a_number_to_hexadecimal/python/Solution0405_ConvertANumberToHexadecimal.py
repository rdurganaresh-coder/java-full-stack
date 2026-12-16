# Problem: Convert a Number to Hexadecimal
# Approach: [Python3] One line
# Source: https://leetcode.com/problems/convert-a-number-to-hexadecimal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0405_ConvertANumberToHexadecimal:
    def toHex(self, num: int) -> str:
        return "{0:x}".format(num) if num >= 0 else "{0:x}".format(num + 2 ** 32)
