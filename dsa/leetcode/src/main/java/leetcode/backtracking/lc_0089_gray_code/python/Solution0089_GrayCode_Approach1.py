# Problem: Gray Code
# Approach: 🔥Simplest Logic Ever|🧠Crazy Explanation |⚡Defeats 100% Solutions[0ms]
# Source: https://leetcode.com/problems/gray-code/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0089_GrayCode_Approach1:
    def grayCode(self, n: int) -> List[int]:
        size = 1 << n  # 2^n
        return [i ^ (i >> 1) for i in range(size)]
