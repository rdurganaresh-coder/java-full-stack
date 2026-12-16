# Problem: Find Unique Binary String
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/find-unique-binary-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1980_FindUniqueBinaryString_Approach3:
    def findDifferentBinaryString(self, nums: List[str]) -> str:
        integers = set()
        for num in nums:
            integers.add(int(num, 2))

        ans = int(nums[0], 2)
        n = len(nums)

        while ans in integers:
            ans = random.randrange(0, 2 ** n)

        s = bin(ans)[2:]
        return "0" * (n - len(s)) + s
