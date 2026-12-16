# Problem: Latest Time by Replacing Hidden Digits
# Approach: 1736. Latest Time by Replacing Hidden Digits, Time complexity: O(1), Space complexity: O(1)
# Source: https://leetcode.com/problems/latest-time-by-replacing-hidden-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1736_LatestTimeByReplacingHiddenDigits_Approach1:
    def maximumTime(self, time_str):
        len_time_str = len(time_str)

        ret_val = ''

        i = 0
        while (i < len_time_str):
            c = time_str[i]
            if (c == '?'):
                if (i == 0):
                    if (time_str[i+1] == '?'):
                        ret_val += '2'
                    elif (time_str[i+1] in ('0', '1', '2', '3')):
                        ret_val += '2'
                    else:
                        ret_val += '1'
                elif (i == 1):
                    if (time_str[i-1] == '?'):
                        ret_val += '3'
                    elif (time_str[i-1] in ('0', '1')):
                        ret_val += '9'
                    else:
                        ret_val += '3'
                elif (i == 3):
                    ret_val += '5'
                elif (i == 4):
                    ret_val += '9'
            else:
                ret_val += c

            i += 1

        return ret_val
