# Problem: Transform to Chessboard
# Approach: Optimal Approach Explained
# Source: https://leetcode.com/problems/transform-to-chessboard/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0782_TransformToChessboard_Approach3:
    def movesToChessboard(self, board: List[List[int]]) -> int:
        n = len(board)
        total_moves = 0

        row_unique_pattern_counts = Counter(map(tuple, board))
        col_unique_pattern_counts = Counter(zip(*board))

        for counts in (row_unique_pattern_counts, col_unique_pattern_counts):
            # Swapping cols only affects the orderings of all rows at the same time
            #      => If there are say 3 or more rows, that are different, no amount of column swapping can fix this 
            #      => Unique row patterns need to be 2 (and same for column patterns by symmetry)
            if len(counts) != 2:
                return -1

            # The frequency of those rows should be equal if n is even or one should be greater by 1
            # E.g. in the case n = 5, there must be 3 rows with the same pattern and 2 of a different pattern
            if sorted(counts.values()) != [n // 2, (n + 1) // 2]:
                return -1

            # Each bit must be opposite in the patterns, if there is the same bit, i.e. 1 on top of a 1
            # then swapping columns won't be able to fix these rows
            pattern1, pattern2 = counts
            for bit1, bit2 in zip(pattern1, pattern2):
                if bit1 == bit2:
                    return -1

            # If we have more 1s than 0s (i.e. count(1s) > n // 2) in any pattern, we choose the first here
            # then we should expect to start with a 1, or a 0 if there aren't more 1s.
            # if n is even though, we can start with either a 0 or a 1 and get a valid pattern
            possible_start_bits = [int(pattern1.count(1) > n // 2)] if n % 2 == 1 else [0, 1]

            # Now for each possible start bit we check if the pattern has the bits we expect, alternating
            # we use i % 2 to get alternating bits and we add start (start + i) % 2 to account for starting at a 1 or not
            # If we have 2 mismatches, then 1 swap will fix them, hence we use mismatches // 2
            min_swaps = math.inf
            for start_bit in possible_start_bits:
                mismatches = 0
                for i, bit in enumerate(pattern1):
                    expected_bit = (start_bit + i) % 2
                    if bit != expected_bit:
                        mismatches += 1
                min_swaps = min(min_swaps, mismatches // 2)

            total_moves += min_swaps

        return total_moves
