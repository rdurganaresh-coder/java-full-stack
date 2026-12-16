# Problem: A Number After a Double Reversal
# Approach: 2119. A Number After a Double Reversal, Time complexity: O(1), Space complexity: O(1)
# Source: https://leetcode.com/problems/a-number-after-a-double-reversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2119_ANumberAfterADoubleReversal_Approach1:
    def isSameAfterReversals(self, num):
        if (num == 0):
            return True

        num_str = str(num)
        len_num_str = len(num_str)

        return num_str[0] != '0' and num_str[len_num_str - 1] != '0'
