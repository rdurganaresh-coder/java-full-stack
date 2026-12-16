# Problem: Subtract the Product and Sum of Digits of an Integer
# Approach: ✨ Simple & Clean | 🧠 Easy Explanation | ✅ Straightforward | 🚀 Beats 100% | 🌱 Beginner-Friendly
# Source: https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2:
    def subtractProductAndSum(self, n: int) -> int:
        dsum = 0
        dproduct = 1

        while n > 0:
            digit = n % 10
            dsum += digit
            dproduct *= digit
            n = n // 10

        return dproduct - dsum
