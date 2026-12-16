# Problem: Find Numbers with Even Number of Digits
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2:
    def findNumbers(self, nums: List[int]) -> int:
        # Counter to count the number of even digit integers
        even_digit_count = 0

        for num in nums:
            # Convert num to string and find its length
            length = len(str(num))
            if length % 2 == 0:
                even_digit_count += 1

        return even_digit_count
