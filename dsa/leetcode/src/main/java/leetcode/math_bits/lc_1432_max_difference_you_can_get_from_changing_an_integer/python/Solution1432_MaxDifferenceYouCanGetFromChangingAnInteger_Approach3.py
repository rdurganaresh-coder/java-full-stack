# Problem: Max Difference You Can Get From Changing an Integer
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/max-difference-you-can-get-from-changing-an-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach3:
    def maxDiff(self, num: int) -> int:
        numStr = str(num)
        uniqueDigits = set(numStr)
        maxVal = num
        minVal = num

        for digit in uniqueDigits:
            for newDigit in '0123456789':
                if numStr[0] == digit and newDigit == '0':
                    continue
                newNumStr = numStr.replace(digit, newDigit)
                newNum = int(newNumStr)
                maxVal = max(maxVal, newNum)
                minVal = min(minVal, newNum)

        return maxVal - minVal
