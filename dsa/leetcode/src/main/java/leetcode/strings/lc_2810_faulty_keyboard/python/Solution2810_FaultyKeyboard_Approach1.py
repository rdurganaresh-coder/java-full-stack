# Problem: Faulty Keyboard
# Approach: 2810. Faulty Keyboard, Time complexity: O(N), Space complexity: O(N)
# Source: https://leetcode.com/problems/faulty-keyboard/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2810_FaultyKeyboard_Approach1:
    def finalString(self, s):
        len_s = len(s)

        ret_val = ''

        i = 0
        while (i < len_s):
            if (s[i] == 'i'):
                ret_val = ret_val[::-1]
            else:
                ret_val += s[i]

            i += 1

        return ret_val
