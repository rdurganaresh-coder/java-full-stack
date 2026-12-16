# Problem: Latest Time You Can Obtain After Replacing Characters
# Approach: 3114. Latest Time You Can Obtain After Repl..., Time complexity: O(1), Space complexity: O(1)
# Source: https://leetcode.com/problems/latest-time-you-can-obtain-after-replacing-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters_Approach1:
    def findLatestTime(self, time_str):
        len_time_str = len(time_str)

        ret_val = ''

        i = 0
        while (i < len_time_str):
            c = time_str[i]
            if (c == '?'):
                if (i == 0):
                    if (time_str[i+1] == '?'):
                        ret_val += '1'
                    elif (time_str[i+1] in ('0', '1')):
                        ret_val += '1'
                    else:
                        ret_val += '0'
                elif (i == 1):
                    if (time_str[i-1] == '?'):
                        ret_val += '1'
                    elif (time_str[i-1] in ('0')):
                        ret_val += '9'
                    elif (time_str[i-1] in ('1')):
                        ret_val += '1'
                    else:
                        ret_val += '0'
                elif (i == 3):
                    ret_val += '5'
                elif (i == 4):
                    ret_val += '9'
            else:
                ret_val += c

            i += 1

        return ret_val
