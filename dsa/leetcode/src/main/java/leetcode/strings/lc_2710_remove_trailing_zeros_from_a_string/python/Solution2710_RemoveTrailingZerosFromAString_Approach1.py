# Problem: Remove Trailing Zeros From a String
# Approach: 2710. Remove Trailing Zeros From a String, Time complexity: O(N), Space complexity: O(1)
# Source: https://leetcode.com/problems/remove-trailing-zeros-from-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2710_RemoveTrailingZerosFromAString_Approach1:
    def removeTrailingZeros(self, num_str):
        len_num_str = len(num_str)
        len_trailing_zeros = 0
        i = len_num_str - 1
        while (i >= 0):
            if (num_str[i] == '0'):
                len_trailing_zeros += 1
            else:
                break

            i -= 1

        return num_str[:len_num_str-len_trailing_zeros]
