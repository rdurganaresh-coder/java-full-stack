# Problem: Ambiguous Coordinates
# Approach: 2 python approaches: enumeration and backtracking 
# Source: https://leetcode.com/problems/ambiguous-coordinates/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0816_AmbiguousCoordinates_Approach2:
    def ambiguousCoordinates(self, s: str) -> List[str]:
        content = s[1:-1]  # Remove parentheses
        n = len(content)
        result = []

        for i in range(1, n):  # Split position for comma
            left_part = content[:i]
            right_part = content[i:]

            left_valid = self.generate_valid_decimals(left_part)
            right_valid = self.generate_valid_decimals(right_part)

            for x in left_valid:
                for y in right_valid:
                    result.append(f"({x}, {y})")

        return result

    def generate_valid_decimals(self, s):
        valid_list = []
        # Option 1: No decimal point
        if self.is_valid_format(s):
            valid_list.append(s)

        # Option 2: Try decimal at each position
        for i in range(1, len(s)):
            candidate = s[:i] + "." + s[i:]
            if self.is_valid_format(candidate):
                valid_list.append(candidate)

        return valid_list

    def is_valid_decimal(self, s):
        try:
            float(s)
            return True
        except ValueError:
            return False

    def is_valid_format(self, s):
        # check if substring is valid
        not_starts_with_zero = not s.startswith("0")
        starts_not_ends_with_zero = s.startswith("0") and not s.endswith("0")
        one_digit_long = (len(s) == 1)
        substr_valid = not_starts_with_zero or starts_not_ends_with_zero or one_digit_long
        if not substr_valid:
            return False

        # check if decimal position is valid
        if one_digit_long and s == ".":
            return False

        if s.startswith("0") and len(s) > 1 and s[1] != ".":
            return False

        if s.endswith("0") and "." in s:
            return False

        return self.is_valid_decimal(s)
