# Problem: Alternating Digit Sum
# Approach: 2544. Alternating Digit Sum, Time complexity: O(N), Space complexity: O(1)
# Source: https://leetcode.com/problems/alternating-digit-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2544_AlternatingDigitSum_Approach1:
    def alternateDigitSum(self, num):
        num_str = str(num)
        digits = [int(d) for d in list(num_str)]
        len_digits = len(digits)

        ret_val = 0
        i = 0
        while (i < len_digits):
            ret_val += digits[i] if (i % 2 == 0) else - digits[i]
            i += 1

        return ret_val
