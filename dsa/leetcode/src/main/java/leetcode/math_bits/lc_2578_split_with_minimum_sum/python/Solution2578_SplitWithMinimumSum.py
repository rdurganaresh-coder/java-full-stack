# Problem: Split With Minimum Sum
# Approach: 🌟 Simplest Solution Python3 💯🔥
# Source: https://leetcode.com/problems/split-with-minimum-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2578_SplitWithMinimumSum:
    def splitNum(self, num: int) -> int:
        nums = list(str(num))
        nums = sorted(nums)
        num1 = ""
        num2 = ""
        for i in range(1, len(nums)+1):
            if i % 2 !=0:
                num1 += nums[i-1]
            else:
                num2 += nums[i-1]
        return int(num1) + int(num2)
        print(num1)
        print(num2)
        print(nums)
