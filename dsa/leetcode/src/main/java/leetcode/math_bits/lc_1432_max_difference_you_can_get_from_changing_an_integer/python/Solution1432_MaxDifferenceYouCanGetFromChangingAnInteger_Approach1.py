# Problem: Max Difference You Can Get From Changing an Integer
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/max-difference-you-can-get-from-changing-an-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach1:
    def maxDiff(self, num: int) -> int:
        def change(x, y):
            return str(num).replace(str(x), str(y))

        min_num = max_num = num
        for x in range(10):
            for y in range(10):
                res = change(x, y)
                # Check if there are leading zeros
                if res[0] != "0":
                    res_i = int(res)
                    min_num = min(min_num, res_i)
                    max_num = max(max_num, res_i)

        return max_num - min_num
