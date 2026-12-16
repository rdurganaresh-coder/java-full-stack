# Problem: Longest Increasing Path in a Matrix
# Approach: Memoized DFS | Increasing Paths Never Loop | Beats 97% | O(M · N) Time & Space | Python + Java
# Source: https://leetcode.com/problems/longest-increasing-path-in-a-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0329_LongestIncreasingPathInAMatrix_Approach1:
    def get_longest_path(self, i, j, matrix, cache, rows, cols):
        if cache[i][j] != 0:
            return cache[i][j]


        max_length = 0
        val = matrix[i][j]


        if i + 1 < rows and matrix[i + 1][j] > val:
            max_length = max(max_length, self.get_longest_path(i + 1, j, matrix, cache, rows, cols))


        if i - 1 >= 0 and matrix[i - 1][j] > val:
            max_length = max(max_length, self.get_longest_path(i - 1, j, matrix, cache, rows, cols))


        if j + 1 < cols and matrix[i][j + 1] > val:
            max_length = max(max_length, self.get_longest_path(i, j + 1, matrix, cache, rows, cols))


        if j - 1 >= 0 and matrix[i][j - 1] > val:
            max_length = max(max_length, self.get_longest_path(i, j - 1, matrix, cache, rows, cols))


        cache[i][j] = 1 + max_length
        return cache[i][j]


    def longestIncreasingPath(self, matrix: list[list[int]]) -> int:
        rows = len(matrix)
        cols = len(matrix[0])
        longest_path_length = 0
        cache = [[0] * cols for _ in range(rows)]


        for i in range(rows):
            for j in range(cols):
                l = self.get_longest_path(i, j, matrix, cache, rows, cols)
                longest_path_length = max(l, longest_path_length)


        return longest_path_length
