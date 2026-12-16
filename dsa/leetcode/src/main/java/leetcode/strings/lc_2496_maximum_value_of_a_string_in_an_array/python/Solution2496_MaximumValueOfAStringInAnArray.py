# Problem: Maximum Value of a String in an Array
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/maximum-value-of-a-string-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2496_MaximumValueOfAStringInAnArray:
    def maximumValue(self, strs):
        mcount = 0
        for i in strs:
            if i.isalpha():
                mcount = max(mcount, len(i))
            elif i.isdigit():
                mcount = max(mcount, int(i))
            else:
                mcount = max(mcount, len(i))
        return mcount
