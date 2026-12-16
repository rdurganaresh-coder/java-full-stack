# Problem: Maximum 69 Number
# Approach: ✅ Simple Trick💡| 100% Runtime Beat ⚡🧩🚀 | 🔍 Maximum 69 Number in O(1) 🪄
# Source: https://leetcode.com/problems/maximum-69-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Python
class Solution1323_Maximum69Number_Approach1:
    def maximum69Number(self, num: int) -> int:
        return int(str(num).replace('6', '9', 1))
