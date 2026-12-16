# Problem: Flip Columns For Maximum Number of Equal Rows
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/flip-columns-for-maximum-number-of-equal-rows/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1:
    def maxEqualRowsAfterFlips(self, matrix: List[List[int]]) -> int:
        num_cols = len(matrix[0])
        max_identical_rows = 0

        for current_row in matrix:
            # Create flipped version using list comprehension
            flipped_row = [1 - x for x in current_row]

            # Count matching rows using list comprehension and sum
            identical_row_count = sum(
                1
                for compare_row in matrix
                if compare_row == current_row or compare_row == flipped_row
            )

            max_identical_rows = max(max_identical_rows, identical_row_count)

        return max_identical_rows
