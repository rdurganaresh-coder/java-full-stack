# Problem: Maximum Trailing Zeros in a Cornered Path
# Approach: Factorization to support large values; O(mn) after factorization
# Source: https://leetcode.com/problems/maximum-trailing-zeros-in-a-cornered-path/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2245_MaximumTrailingZerosInACorneredPath:
    def maxTrailingZeros(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        two_five_factors = []
        for row in grid:
            factors_row = []
            for num in row:
                twos = fives = 0
                while num % 2 == 0:
                    num //= 2
                    twos += 1
                while num % 5 == 0:
                    num //= 5
                    fives += 1
                factors_row.append((twos, fives))
            two_five_factors.append(factors_row)

        def cum_dir(start: tuple[int, int], major_len: int, major_dir: tuple[int, int], minor_len: int, minor_dir: tuple[int, int]) -> list[list[tuple[int, int]]]:
            cum = [[0] * n for _ in range(m)]
            row_start, col_start = start
            for _ in range(major_len):
                row, col = row_start, col_start
                cum_twos = cum_fives = 0
                for __ in range(minor_len):
                    cum_twos += two_five_factors[row][col][0]
                    cum_fives += two_five_factors[row][col][1]
                    cum[row][col] = (cum_twos, cum_fives)
                    row += minor_dir[0]
                    col += minor_dir[1]
                row_start += major_dir[0]
                col_start += major_dir[1]
            return cum

        right = cum_dir((0, 0), m, (1, 0), n, (0, 1))
        left = cum_dir((0, n-1), m, (1, 0), n, (0, -1))
        down = cum_dir((0, 0), n, (0, 1), m, (1, 0))
        up = cum_dir((m-1, 0), n, (0, 1), m, (-1, 0))

        max_zeros = 0
        for row in range(m):
            for col in range(n):
                for horizontal, vertical in ((right, down), (right, up), (left, down), (left, up)):
                    max_zeros = max(
                        min(
                            horizontal[row][col][0] + vertical[row][col][0] - two_five_factors[row][col][0],
                            horizontal[row][col][1] + vertical[row][col][1] - two_five_factors[row][col][1],
                        ),
                        max_zeros,
                    )

        return max_zeros
