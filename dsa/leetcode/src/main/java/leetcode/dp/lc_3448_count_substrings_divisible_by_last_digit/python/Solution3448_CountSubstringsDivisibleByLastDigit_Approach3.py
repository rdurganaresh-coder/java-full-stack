# Problem: Count Substrings Divisible By Last Digit
# Approach: Just Math -  Using frequency arrays - Beats 100%
# Source: https://leetcode.com/problems/count-substrings-divisible-by-last-digit/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3448_CountSubstringsDivisibleByLastDigit_Approach3:
    def countSubstrings(self, s: str) -> int:
        n = len(s)
        ans = 0

        f3 = [0] * 3
        f9 = [0] * 9
        f6 = [0] * 6
        f7 = [[0] * 7 for _ in range(6)]

        pref3, pref6, pref9, pref7 = 0, 0, 0, 0
        f3[0] = 1
        f6[0] = 1
        f9[0] = 1
        f7[0][0] = 1

        f = [1, 5, 4, 6, 2, 3]  
        for j in range(n):
            d = int(s[j])
            pref3 = (pref3 + d) % 3
            pref6 = (pref6 * 4 + d) % 6
            pref9 = (pref9 + d) % 9
            pref7 = (pref7 * 10 + d) % 7

            if d == 0:
                pass
            elif d in (1, 2, 5):
                ans += (j + 1)
            elif d == 3:
                ans += f3[pref3]
            elif d == 6:
                needed = pref6  
                for r in range(6):
                    if (4 * r) % 6 == needed:
                        ans += f6[r]
            elif d == 9:
                ans += f9[pref9]
            elif d == 7:
                for r in range(6):
                    t = (j + 1 - r) % 6  
                    needed = (pref7 * f[t]) % 7
                    ans += f7[r][needed]
            elif d == 4:
                contrib = 1
                if j >= 1:
                    if int(s[j - 1:j + 1]) % 4 == 0:
                        contrib += j
                ans += contrib
            elif d == 8:
                contrib = 1 
                if j >= 1:
                    if int(s[j - 1:j + 1]) % 8 == 0:
                        contrib += 1 
                if j >= 2:
                    if int(s[j - 2:j + 1]) % 8 == 0:
                        contrib += (j - 1)
                ans += contrib

            f3[pref3] += 1
            f6[pref6] += 1
            f9[pref9] += 1
            f7[(j + 1) % 6][pref7] += 1

        return ans
