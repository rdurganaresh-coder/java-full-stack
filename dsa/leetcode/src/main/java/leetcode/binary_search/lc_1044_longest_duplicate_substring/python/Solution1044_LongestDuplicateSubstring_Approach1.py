# Problem: Longest Duplicate Substring
# Approach: Rabin-Karp algorithm with double hashing and binary search. Not too fast but very beautiful!!
# Source: https://leetcode.com/problems/longest-duplicate-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1044_LongestDuplicateSubstring_Approach1:
    def longestDupSubstring(self, s: str) -> str:

        def get_ls(s, base, mod):

            ln = len(s)
            hash_ls = [0] * (ln+1)
            pow_ls = [1]*(ln+1)

            for i in range(1, ln+1):

                hash_ls[i] = (hash_ls[i-1]*base + ord(s[i-1]))%mod

                pow_ls[i] = (pow_ls[i-1]*base)%mod

            return hash_ls, pow_ls

        def get_hash(l, r, hash_ls, pow_ls, mod):

            l, r = min(l,r), max(l,r)

            return (hash_ls[r] - hash_ls[l] * pow_ls[r-l])%mod

        lns = len(s)
        base1 = 131
        base2 = 31
        mod1 = 10**9+5
        mod2 = 10**9+7

        hash_ls1, pow_ls1 = get_ls(s, base1, mod1)
        hash_ls2, pow_ls2 = get_ls(s, base2, mod2)


        def is_sub(ln):

            cur_st = set()

            cur_hash1 = hash_ls1[ln]
            cur_hash2 = hash_ls2[ln]

            l = 0

            r = ln

            cur_st.add((cur_hash1, cur_hash2))

            for i in range(1, lns-ln+1):

                l+=1

                r+=1

                cur_hash1 = get_hash(l, r, hash_ls1, pow_ls1, mod1)

                cur_hash2 = get_hash(l, r, hash_ls2, pow_ls2, mod2)

                if (cur_hash1, cur_hash2) in cur_st:

                    return s[l:r]

                else:

                    cur_st.add((cur_hash1, cur_hash2))


            return ""

        low = 1

        high = lns

        res = ""

        while low <= high:

            mid = (low+high)//2

            cur_res = is_sub(mid)

            if cur_res:

                res = cur_res

                low = mid+1

            else:

                high=mid-1

        return res
