# Problem: Reformat Phone Number
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/reformat-phone-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1694_ReformatPhoneNumber_Approach1:
    def reformatNumber(self, s: str) -> str:
        return '-'.join(findall(r'...(?=..+|$)|..',re.sub(r'\D','',s)))
