# Problem: Split Message Based on Limit
# Approach: Piecewise Root-Finding via Single-Step Newton [O(N) Time, O(1) Search Space]
# Source: https://leetcode.com/problems/split-message-based-on-limit/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2468_SplitMessageBasedOnLimit_Approach2:
    def splitMessage(self, message: str, limit: int) -> List[str]:
        M = len(message)

        # Define the structural intervals for k-digits
        # Each tuple: (k, interval_min, interval_max, derivative_modifier, constant_offset)
        intervals = [
            (1, 1, 9, 5, 0),
            (2, 10, 99, 7, 9),
            (3, 100, 999, 9, 108),
            (4, 1000, 9999, 11, 1107)
        ]

        target_b = -1

        for k, start, end, deriv_mod, offset in intervals:
            f_prime = limit - deriv_mod

            # If the derivative is zero or negative, expanding b inside this 
            # interval yields zero or negative additional capacity per step.
            if f_prime <= 0:
                continue

            # Evaluate the continuous linear function at the start boundary seed
            f_start = start * f_prime + offset - M

            # Exact single-step Newton update
            real_b = float(start) - (f_start / f_prime)
            candidate_b = int(float(math.ceil(real_b)))

            # Validate that the root lands cleanly within this digit structural frame
            if start <= candidate_b <= end:
                target_b = candidate_b
                break

        if target_b == -1:
            return []

        # ---------------------------------------------------------
        # Deterministic Slicing Step
        # ---------------------------------------------------------
        result = []
        cursor = 0
        for a in range(1, target_b + 1):
            suffix = f"<{a}/{target_b}>"
            payload_space = limit - len(suffix)

            chunk = message[cursor : cursor + payload_space]
            result.append(f"{chunk}{suffix}")
            cursor += payload_space

        return result
