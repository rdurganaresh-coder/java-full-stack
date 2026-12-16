# Problem: Find Special Substring of Length K
# Approach: 🌟 Beats 100% and Simplest Solution Python3 💯🔥
# Source: https://leetcode.com/problems/find-special-substring-of-length-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3456_FindSpecialSubstringOfLengthK_Approach2:
    def hasSpecialSubstring(self, s: str, k: int) -> bool:
        my_s = s[0]
        for i in range(1, len(s)):
            if my_s[-1] == s[i]:
                my_s += s[i] 
            else:
                my_s += " "
                my_s += s[i]
        my_l = my_s.split(" ")
        for i in my_l:
            if len(i) == k:
                return True
        return False
