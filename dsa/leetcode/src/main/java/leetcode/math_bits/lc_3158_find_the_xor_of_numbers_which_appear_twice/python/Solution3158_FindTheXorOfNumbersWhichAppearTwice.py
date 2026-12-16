# Problem: Find the XOR of Numbers Which Appear Twice
# Approach: CPp / JAvA / PyTHON ||🫅Bit Manipulation ||👍100% beats ||😊Easy to understand
# Source: https://leetcode.com/problems/find-the-xor-of-numbers-which-appear-twice/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class Solution3158_FindTheXorOfNumbersWhichAppearTwice:
    def duplicateNumbersXOR(self, nums):
        freq = defaultdict(int)
        xor = 0
        for num in nums:
            freq[num] += 1
            if freq[num] == 2:
                xor ^= num
        return xor
