# Problem: Reformat Phone Number
# Approach: 🌟 Simplest Solution Python3 💯🔥
# Source: https://leetcode.com/problems/reformat-phone-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1694_ReformatPhoneNumber_Approach2:
    def reformatNumber(self, number: str) -> str:
        s = [i for i in number if i.isdigit()]
        res = [s[i: i + 3] for i in range(0, len(s), 3)]
        if len(res[-1]) == 1:
            c = res[-2].pop()
            res[-1].insert(0, c)
        return "-".join("".join(i) for i in res)
