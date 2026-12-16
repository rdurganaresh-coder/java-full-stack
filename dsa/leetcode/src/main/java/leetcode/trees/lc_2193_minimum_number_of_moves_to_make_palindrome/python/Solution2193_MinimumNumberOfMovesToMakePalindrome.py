# Problem: Minimum Number of Moves to Make Palindrome
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/minimum-number-of-moves-to-make-palindrome/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2193_MinimumNumberOfMovesToMakePalindrome:
    def minMovesToMakePalindrome(self, s: str) -> int:
        s =list(s)
        i = 0
        n = len(s)-1
        ans = 0
        while i<n:
            k = n
            while k > i and s[k] != s[i]:
                k -= 1
            if k == i:
                s[i], s[i+1] = s[i+1], s[i]
                ans += 1
            else:
                while k < n:
                    s[k], s[k+1] = s[k+1], s[k]
                    k += 1
                    ans += 1
                i += 1
                n -= 1
        return ans
