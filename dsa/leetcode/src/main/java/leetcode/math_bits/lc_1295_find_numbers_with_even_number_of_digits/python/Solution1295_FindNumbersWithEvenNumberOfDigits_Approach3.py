# Problem: Find Numbers with Even Number of Digits
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3:
    def findNumbers(self, nums: List[int]) -> int:
        # Counter to count the number of even digit integers
        even_digit_count = 0

        for num in nums:
            # Compute the number of digits in num
            digit_count = int(math.floor(math.log10(num))) + 1
            if digit_count % 2 == 0:
                even_digit_count += 1

        return even_digit_count
