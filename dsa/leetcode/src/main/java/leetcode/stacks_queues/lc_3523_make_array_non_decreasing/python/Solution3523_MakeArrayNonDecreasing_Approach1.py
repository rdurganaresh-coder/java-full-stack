# Problem: Make Array Non-decreasing
# Approach: ⌛📌1-LINER🍨|| ✅💻SUPER SIMPLE SOLUTION🗝️|| BEATS 💯【C++/Java/Py3/Js】⭕💌
# Source: https://leetcode.com/problems/make-array-non-decreasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3523_MakeArrayNonDecreasing_Approach1:
    def maximumPossibleSize(self, nums):
        prev, size = -1, 0; [((prev := num), (size := size + 1)) for num in nums if num >= prev]; return size
