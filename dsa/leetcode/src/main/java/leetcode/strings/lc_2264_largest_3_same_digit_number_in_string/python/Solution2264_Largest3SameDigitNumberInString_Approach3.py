# Problem: Largest 3-Same-Digit Number in String
# Approach: ✅ Simple Trick💡|100% Runtime Beat⚡🧩🚀 Sliding Window 💡🚀|🔍Largest Good Integer via Direct Scan🎯
# Source: https://leetcode.com/problems/largest-3-same-digit-number-in-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2264_Largest3SameDigitNumberInString_Approach3:
    def largestGoodInteger(self, num: str) -> str:
        best = ""
        for i in range(len(num) - 2):
            if num[i] == num[i+1] == num[i+2]:
                best = max(best, num[i:i+3])
        return best
