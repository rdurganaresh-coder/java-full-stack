# Problem: Number Complement
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/number-complement/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0476_NumberComplement:
    def findComplement(self, v: int) -> int:
        return 2**v.bit_length()-1^v
