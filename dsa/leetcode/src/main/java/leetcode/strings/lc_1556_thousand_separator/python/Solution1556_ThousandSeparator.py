# Problem: Thousand Separator
# Approach: 1556. Thousand Separator, Time complexity: O(N), Space complexity: O(N)
# Source: https://leetcode.com/problems/thousand-separator/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1556_ThousandSeparator:
    def thousandSeparator(self, num):
        num_str = str(num)
        len_num_str = len(num_str)

        ret_val = ''

        i = len(num_str) - 1
        while (i >= 0):
            c = num_str[i]
            if ((len_num_str-i) % 3 != 0):
                ret_val = c + ret_val
            else:
                ret_val = '.' + c + ret_val

            i -= 1

        if (not ret_val.startswith('.')):
            return ret_val
        else:
            return ret_val[1:]
