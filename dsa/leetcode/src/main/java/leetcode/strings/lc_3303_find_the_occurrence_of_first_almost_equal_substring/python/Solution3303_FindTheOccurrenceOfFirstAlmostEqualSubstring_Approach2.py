# Problem: Find the Occurrence of First Almost Equal Substring
# Approach: 🚀 [C++/Python/Java] Clean O(N + M) Bidirectional Z-Algorithm | 100% Deterministic ⚡
# Source: https://leetcode.com/problems/find-the-occurrence-of-first-almost-equal-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2:
    def minStartingIndex(self, s: str, pattern: str) -> int:
        def compute_z(st: str) -> list[int]:
            L = len(st)
            z = [0] * L
            l, r = 0, 0
            for i in range(1, L):
                if i <= r:
                    z[i] = min(r - i + 1, z[i - l])
                while i + z[i] < L and st[z[i]] == st[i + z[i]]:
                    z[i] += 1
                if i + z[i] - 1 > r:
                    l = i
                    r = i + z[i] - 1
            return z

        n, m = len(s), len(pattern)
        if m > n:
            return -1

        s1 = pattern + "#" + s
        z1 = compute_z(s1)

        s2 = pattern[::-1] + "#" + s[::-1]
        z2 = compute_z(s2)

        for i in range(n - m + 1):
            lcp = min(z1[m + 1 + i], m)
            rev_idx = n - m - i
            lcs = min(z2[m + 1 + rev_idx], m)
            if lcp + lcs >= m - 1:
                return i
        return -1
