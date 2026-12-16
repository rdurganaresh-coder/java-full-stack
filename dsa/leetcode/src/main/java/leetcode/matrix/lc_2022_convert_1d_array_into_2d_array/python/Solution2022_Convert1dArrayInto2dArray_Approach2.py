# Problem: Convert 1D Array Into 2D Array
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/convert-1d-array-into-2d-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2022_Convert1dArrayInto2dArray_Approach2:
    def construct2DArray(
        self, original: list[int], m: int, n: int
    ) -> list[list[int]]:
        # Check if it is possible to form an m x n 2D array
        if m * n != len(original):
            # If not, return an empty array
            return []

        # Initialize the result 2D array with m rows and n columns
        result_array = [[0] * n for _ in range(m)]

        # Fill the 2D array with elements from the original array
        for i in range(len(original)):
            row, col = divmod(i, n)  # quotient, remainder of i / n
            result_array[row][col] = original[i]

        return result_array
