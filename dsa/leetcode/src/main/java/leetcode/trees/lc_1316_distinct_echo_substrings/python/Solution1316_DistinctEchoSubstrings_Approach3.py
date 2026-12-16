# Problem: Distinct Echo Substrings
# Approach: rolling Hash Rabin Karp
# Source: https://leetcode.com/problems/distinct-echo-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1316_DistinctEchoSubstrings_Approach3:
    def distinctEchoSubstrings(self, text: str) -> int:
        n = len(text)
        base = 131
        mod = 10**9 + 7

        # prefix hash for rolling-hash
        h = [0] * (n + 1)
        power = [1] * (n + 1)

        for i in range(n):
            h[i+1] = (h[i] * base + ord(text[i])) % mod
            power[i+1] = (power[i] * base) % mod

        def get_hash(l, r):
            """hash of substring text[l:r]"""
            return (h[r] - h[l] * power[r-l]) % mod

        seen = set()

        for length in range(1, n // 2 + 1):
            for i in range(n - 2 * length + 1):
                if get_hash(i, i+length) == get_hash(i+length, i+2*length):
                    seen.add(get_hash(i, i+2*length))

        return len(seen)
