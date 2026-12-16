# Problem: Check if The Number is Fascinating
# Approach: 🌟 Beats 100% | Python3 One Line 💯🔥🗿
# Source: https://leetcode.com/problems/check-if-the-number-is-fascinating/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2729_CheckIfTheNumberIsFascinating_Approach3:
    def isFascinating(self, n: int) -> bool:
        return sorted(str(n) + str(2 * n) + str(3 * n)) == ['1', '2', '3', '4', '5', '6', '7', '8', '9']
