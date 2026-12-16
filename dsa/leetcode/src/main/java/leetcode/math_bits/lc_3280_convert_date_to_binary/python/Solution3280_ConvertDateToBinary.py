# Problem: Convert Date to Binary
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/convert-date-to-binary/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3280_ConvertDateToBinary:
    def convertDateToBinary(self, date):
        s = ""
        dates = date.split('-')
        length = len(dates)
        for i in range(length):
            inte = bin(int(dates[i]))[2:]
            s += str(inte)
            if i != length-1:
                s += '-'
        return s
