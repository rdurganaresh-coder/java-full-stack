# Problem: Count Numbers with Non-Decreasing Digits
# Approach: Nothing fancy, just Digit DP general implementation
# Source: https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3519_CountNumbersWithNonDecreasingDigits_Approach2:
    def countNumbers(self, l: str, r: str, b: int) -> int:
        self.MOD = int(1e9 + 7)
        l = self.to_base(int(l) - 1, b)
        r = self.to_base(int(r), b)
        return (self.count_upto_num(r, b) - self.count_upto_num(l, b) + self.MOD) % self.MOD

    def count_upto_num(self, num_arr, base):
        memo = [[[-1] * 2 for _ in range(10)] for _ in range(len(num_arr))]

        def digit_dp(idx, prev_digit, tight):
            if idx == len(num_arr):
                return 1
            if memo[idx][prev_digit][tight] != -1:
                return memo[idx][prev_digit][tight]
            min_digit = prev_digit
            max_digit = num_arr[idx] if tight else base - 1
            count = 0
            for digit in range(min_digit, max_digit + 1):
                count = (count + digit_dp(idx + 1, digit, tight and digit == max_digit)) % self.MOD
            memo[idx][prev_digit][tight] = count
            return count

        return digit_dp(0, 0, True)

    def to_base(self, num, base):
        if num == 0:
            return [0]
        num = int(num)
        result = deque()
        while num > 0:
            result.appendleft(num % base)
            num //= base
        return list(result)
