# Problem: Count Numbers with Non-Decreasing Digits
# Approach: 2 DPs
# Source: https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


MOD = 10**9 + 7

class Solution3519_CountNumbersWithNonDecreasingDigits_Approach3:
    def countNumbers(self, l: str, r: str, b: int) -> int:
        def base_b(x):
            res = ''

            while x:
                c = x % b
                x //= b
                res += str(c)

            return res[::-1]

        @cache
        def rec(idx, suf, pre, ws):
            if idx < 0:
                return 0

            ans = 0
            ceil = int(S[idx])
            if idx == 0:
                if suf:
                    ans += min(ceil, pre)
                else:
                    ans += min(ceil - 1, pre)

                return ans

            if suf:
                # continue on suf
                for i in range(1, min(pre, ceil) + 1):
                    ans += rec(idx - 1, True, i, ws) + 1

                # go off suf
                for i in range(ceil + 1, pre + 1):
                    ans += rec(idx - 1, i < ceil, i, ws) + 1

            else:
                # try all digits
                for i in range(1, pre + 1):
                    ans += rec(idx - 1, i < ceil, i, ws) + 1

            return ans % MOD

        l = base_b(int(l) - 1)
        r = base_b(int(r))

        def _format(s):
            if not s:
                return ''

            res = [s[0]]
            for i in range(1, len(s)):
                if res[-1] > s[i]:
                    nxt = s[i]
                    while res and res[-1] >= nxt:
                        nxt = res.pop()

                    idx = len(res)
                    c = int(s[idx]) - 1
                    if c:
                        res.append(str(c))
                    res.extend([str(b - 1) for _ in range(len(s) - idx - 1)])
                    break
                else:
                    res.append(s[i])

            return ''.join(res)

        S = _format(l)
        n = len(S)
        ans1 = rec(n - 1, True, b - 1, 1)

        S = _format(r)
        n = len(S)
        ans2 = rec(n - 1, True, b - 1, 2)

        return (ans2 - ans1) % MOD
