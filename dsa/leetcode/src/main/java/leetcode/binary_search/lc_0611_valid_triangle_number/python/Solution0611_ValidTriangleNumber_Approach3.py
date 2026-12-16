# Problem: Valid Triangle Number
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
# Source: https://leetcode.com/problems/valid-triangle-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0611_ValidTriangleNumber_Approach3:
    def triangleNumber(self, sides: list[int]) -> int:
        sides.sort()
        n = len(sides)
        totalTriangles = 0

        for longest in range(n - 1, 1, -1):
            left, right = 0, longest - 1
            while left < right:
                if sides[left] + sides[right] > sides[longest]:
                    totalTriangles += (right - left)
                    right -= 1
                else:
                    left += 1

        return totalTriangles
