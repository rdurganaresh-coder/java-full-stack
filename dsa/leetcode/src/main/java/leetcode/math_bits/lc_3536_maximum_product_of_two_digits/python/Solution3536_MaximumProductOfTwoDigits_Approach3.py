# Problem: Maximum Product of Two Digits
# Approach: Python3 ||  2 lines, nlargest || T/S: 99% / 99%
# Source: https://leetcode.com/problems/maximum-product-of-two-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3536_MaximumProductOfTwoDigits_Approach3:
    def maxProduct(self, n: int) -> int:

       digit1, digit2 = nlargest(2, list(map(int, str(n))))

       return digit1 * digit2
