# Problem: Super Palindromes
# Approach: 2 Approaches Explained 🔥 → Optimized Beats 100%
# Source: https://leetcode.com/problems/super-palindromes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0906_SuperPalindromes_Approach2:

    def isPalindrome(self, word: str) -> bool:
        return word == word[::-1]

    def superpalindromesInRange(self, left: str, right: str) -> int:
        L, R = int(left), int(right)
        MAGIC = 100000 # 10^5

        res = 0

        # odd length
        for num in range(MAGIC):
            s = str(num)
            t = s + s[-2::-1]
            v = int(t) ** 2
            if v > R:
                break
            if v >= L and self.isPalindrome(str(v)):
                res += 1

        # even length
        for num in range(MAGIC):
            s = str(num)
            t = s + s[::-1]
            v = int(t) ** 2
            if v > R:
                break
            if v >= L and self.isPalindrome(str(v)):
                res += 1

        return res
