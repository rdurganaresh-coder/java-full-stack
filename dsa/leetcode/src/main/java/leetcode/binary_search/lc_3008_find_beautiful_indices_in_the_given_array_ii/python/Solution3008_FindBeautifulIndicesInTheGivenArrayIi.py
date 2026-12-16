# Problem: Find Beautiful Indices in the Given Array II
# Approach: Rolling Hash | Mod
# Source: https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3008_FindBeautifulIndicesInTheGivenArrayIi:
    def beautifulIndices(self, s: str, a: str, b: str, k: int) -> List[int]:
        base = 27
        mod = (1 << 61) - 1
        hashes = [0] * (len(s) + 1)
        a_hash, b_hash = 0, 0
        powers = [1] * (len(s) + 1)

        for i, ch in enumerate(s):
            hashes[i+1] = (hashes[i] * base + (ord(ch) - 97)) % mod
            powers[i+1] = (powers[i] * base) % mod

        for i, ch in enumerate(a):
            a_hash = (a_hash * base + (ord(ch) - 97)) % mod

        for i, ch in enumerate(b):
            b_hash = (b_hash * base + (ord(ch) - 97)) % mod

        b_hash_indexes = []

        for i in range(len(s) - len(b) + 1):
            hsh = (hashes[i + len(b)] - hashes[i] * powers[len(b)]) % mod

            if hsh == b_hash:
                b_hash_indexes.append(i)

        indexes = []

        for i in range(len(s) - len(a) + 1):
            hsh = (hashes[i + len(a)] - hashes[i] * powers[len(a)] ) % mod

            if hsh == a_hash:
                ci = bisect_left(b_hash_indexes, i)
                li = bisect_left(b_hash_indexes, i - k)
                ri = bisect_right(b_hash_indexes, i + k)

                if (ri - ci) >= 1 or (ci - li) >= 1:
                    indexes.append(i)

        return indexes
