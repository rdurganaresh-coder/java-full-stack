# Problem: Check If String Is Transformable With Substring Sort Operations
# Approach: 1585. Check If String Is Transformable With Substring Sort Operations
# Source: https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach3:
    def isTransformable(self, s: str, t: str) -> bool:
        digits_positions = defaultdict(list)
        for i in range(len(s)-1, -1, -1):
            digits_positions[int(s[i])].append(i)

        for char in t:
            digit = int(char)
            if not digits_positions[digit]:
                return False
            position = digits_positions[digit].pop()
            for smaller_digit in range(digit):
                if digits_positions[smaller_digit] and digits_positions[smaller_digit][-1] < position:
                    return False
        return True
