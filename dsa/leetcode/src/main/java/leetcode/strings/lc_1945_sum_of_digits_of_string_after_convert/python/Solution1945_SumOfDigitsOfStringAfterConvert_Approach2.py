# Problem: Sum of Digits of String After Convert
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/sum-of-digits-of-string-after-convert/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1945_SumOfDigitsOfStringAfterConvert_Approach2:
    def getLucky(self, s: str, k: int) -> int:
        # Convert the string to a number by summing digit values
        current_number = 0
        for ch in s:
            position = ord(ch) - ord("a") + 1
            while position > 0:
                current_number += position % 10
                position //= 10

        # Apply digit sum transformations k-1 times
        for i in range(1, k):
            digit_sum = 0
            while current_number > 0:
                digit_sum += current_number % 10
                current_number //= 10
            current_number = digit_sum

            # Break early if the current number becomes less than 10
            if current_number < 10:
                break

        return current_number
