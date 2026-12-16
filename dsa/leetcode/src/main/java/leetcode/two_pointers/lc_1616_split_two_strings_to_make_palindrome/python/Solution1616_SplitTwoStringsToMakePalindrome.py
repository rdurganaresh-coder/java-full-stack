# Problem: Split Two Strings to Make Palindrome
# Approach: 思路记录
# Source: https://leetcode.com/problems/split-two-strings-to-make-palindrome/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1616_SplitTwoStringsToMakePalindrome:
    def checkPalindromeFormation(self, a: str, b: str) -> bool:
        def check(a:str, b:str) -> bool:
            n = len(a)
            l = 0
            r = n - 1
            while l < r and a[l] == b[r]:
                l += 1
                r -= 1
            t = a[l:r+1]
            p = b[l:r+1]
            return t == t[::-1] or p == p[::-1]
        return check(a,b) or check(b,a)
