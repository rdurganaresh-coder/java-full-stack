# Problem: Separate the Digits in an Array
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/separate-the-digits-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2553_SeparateTheDigitsInAnArray_Approach3:
    def separateDigits(self, nums: List[int]) -> List[int]:

        result = []

        for num in nums:

            s = str(num)

            for ch in s:

                result.append(int(ch))

        return result
