# Problem: Defuse the Bomb
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/defuse-the-bomb/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1652_DefuseTheBomb_Approach1:
    def decrypt(self, code: List[int], k: int) -> List[int]:
        result = [0] * len(code)
        # If k is 0, return the result directly.
        if k == 0:
            return result
        for i in range(len(result)):
            if k > 0:
                # If k is greater than 0, store the sum of next k numbers.            
                for j in range(i + 1, i + k + 1):
                    result[i] += code[j % len(code)]
            else:
                # If k is less than 0, store the sum of previous -1*k numbers.
                for j in range(i - abs(k), i):
                    result[i] += code[(j + len(code)) % len(code)]
        return result
