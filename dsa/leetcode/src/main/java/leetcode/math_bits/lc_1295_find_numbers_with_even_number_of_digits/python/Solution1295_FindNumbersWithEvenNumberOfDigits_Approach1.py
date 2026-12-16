# Problem: Find Numbers with Even Number of Digits
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1:
    # Helper function to check if the number of digits is even
    def hasEvenDigits(self, num: int) -> bool:
        digit_count = 0
        while num:
            digit_count += 1
            num //= 10
        return digit_count & 1 == 0

    def findNumbers(self, nums: List[int]) -> int:
        # Counter to count the number of even digit integers
        even_digit_count = 0

        for num in nums:
            if self.hasEvenDigits(num):
                even_digit_count += 1

        return even_digit_count
