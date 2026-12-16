# Problem: Subtract the Product and Sum of Digits of an Integer
# Approach: 💻⌛EASY SOLUTION🗝️| BEATS 100% ✅⚡| (C++/Java/Python/Javascript)🍨
# Source: https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1:
    def subtractProductAndSum(self, n: int) -> int:
        sum_digits = 0
        product_digits = 1

        while n > 0:
            digit = n % 10
            sum_digits += digit
            product_digits *= digit
            n //= 10

        return product_digits - sum_digits
