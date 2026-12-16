# Problem: Number of Adjacent Elements With the Same Color
# Approach: Number of Adjacent Elements With the Same Color + Complexity Analysis
# Source: https://leetcode.com/problems/number-of-adjacent-elements-with-the-same-color/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


"""
Complexity Analysis:
    - Time Complexity: O(n)
    - Space Complexity: O(n)
"""

class Solution2672_NumberOfAdjacentElementsWithTheSameColor:
    def colorTheArray(self, n: int, queries: List[List[int]]) -> List[int]:
        colors = [0] * n
        answer = []
        adjacent_same_color = 0
        for index, new_color in queries:
            old_color = colors[index]
            if index > 0:
                if colors[index - 1] == old_color and old_color != 0:
                    adjacent_same_color -= 1
                if colors[index - 1] == new_color and new_color != 0:
                    adjacent_same_color += 1
            if index < n - 1:
                if colors[index + 1] == old_color and old_color != 0:
                    adjacent_same_color -= 1
                if colors[index + 1] == new_color and new_color != 0:
                    adjacent_same_color += 1
            colors[index] = new_color
            answer.append(adjacent_same_color)
        return answer
