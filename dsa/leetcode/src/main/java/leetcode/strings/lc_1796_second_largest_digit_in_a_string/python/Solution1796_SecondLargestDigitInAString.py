# Problem: Second Largest Digit in a String
# Approach: ✅✅✅BEATS 100% RUNTIME⌛ & MEMORY🧠 | VERY EASY SOLUTION WITH EXPLANATION | (C++/Py3/java/JS)💌
# Source: https://leetcode.com/problems/second-largest-digit-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1796_SecondLargestDigitInAString:
    def secondHighest(self, s: str) -> int:
        nums = "1234567890"
        digits = []
        for i in range(len(s)):
            if s[i] in nums:
                digits.append(int(s[i]))
        digits = set(digits)
        if len(digits) > 0:
            digits.remove(max(digits))
            if len(digits) > 0:
                return max(digits)
            else:
                return -1       
        else:
            return -1
