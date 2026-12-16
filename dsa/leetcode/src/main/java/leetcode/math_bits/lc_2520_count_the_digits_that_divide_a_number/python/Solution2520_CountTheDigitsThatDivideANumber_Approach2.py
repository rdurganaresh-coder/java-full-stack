# Problem: Count the Digits That Divide a Number
# Approach: 2520. Count the Digits That Divide a Number, Time complexity: O(N), Space complexity: O(N)
# Source: https://leetcode.com/problems/count-the-digits-that-divide-a-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class Solution2520_CountTheDigitsThatDivideANumber_Approach2:
    def countDigits(self, num):
        num_str = str(num)
        digits = [int(d) for d in list(num_str)]
        digit_to_freq_map = defaultdict(int)
        for digit in digits:
            digit_to_freq_map[digit] += 1

        ret_val = 0
        for digit, freq in digit_to_freq_map.items():
            ret_val += freq if (num % digit == 0) else 0

        return ret_val
