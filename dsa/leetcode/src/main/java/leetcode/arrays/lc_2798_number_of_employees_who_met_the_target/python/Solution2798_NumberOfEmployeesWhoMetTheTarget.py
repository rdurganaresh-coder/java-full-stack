# Problem: Number of Employees Who Met the Target
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/number-of-employees-who-met-the-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2798_NumberOfEmployeesWhoMetTheTarget(object):
    def numberOfEmployeesWhoMetTarget(self, hours, target):
        count = 0
        for i in hours:
            if target <= i:
                count  += 1
        return count
