# Problem: Count of Integers
# Approach: DP O(4*max_sum*log_10(num2))
# Source: https://leetcode.com/problems/count-of-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2719_CountOfIntegers_Approach2:
    def count(self, num1: str, num2: str, min_sum: int, max_sum: int) -> int:
        n = max(len(num1), len(num2))
        num1, num2 = num1.zfill(n), num2.zfill(n)

        class State:
            PREFIX_MATCH = "PREFIX_MATCH"
            PREFIX_MATCH_MAX = "PREFIX_MATCH_MAX"
            PREFIX_MATCH_MIN = "PREFIX_MATCH_MIN"
            PREFIX_WITHIN = "PREFIX_WITHIN"

        @cache
        def dp(dig_index, dig_sum, state):
            if dig_sum > max_sum:
                return 0
            if dig_index == n:
                return 1 if dig_sum >= min_sum else 0

            a, b = int(num1[dig_index]), int(num2[dig_index])

            match state:
                case State.PREFIX_MATCH:
                    if a == b:
                        return dp(dig_index + 1, dig_sum + a, State.PREFIX_MATCH)
                    at_a = dp(dig_index + 1, dig_sum + a, State.PREFIX_MATCH_MIN)
                    at_b = dp(dig_index + 1, dig_sum + b, State.PREFIX_MATCH_MAX)
                    between = 0
                    for x in range(a + 1, b):
                        between += dp(dig_index + 1, dig_sum + x, State.PREFIX_WITHIN)
                    return at_a + at_b + between
                case State.PREFIX_MATCH_MAX:
                    between = dp(dig_index + 1, dig_sum + b, State.PREFIX_MATCH_MAX)
                    for x in range(0, b):
                        between += dp(dig_index + 1, dig_sum + x, State.PREFIX_WITHIN)
                    return between
                case State.PREFIX_MATCH_MIN:
                    between = dp(dig_index + 1, dig_sum + a, State.PREFIX_MATCH_MIN)
                    for x in range(a + 1, 10):
                        between += dp(dig_index + 1, dig_sum + x, State.PREFIX_WITHIN)
                    return between
                case State.PREFIX_WITHIN:
                    between = 0
                    for x in range(0, 10):
                        between += dp(dig_index + 1, dig_sum + x, State.PREFIX_WITHIN)
                    return between
        return dp(0, 0, State.PREFIX_MATCH) % (10 ** 9 + 7)
