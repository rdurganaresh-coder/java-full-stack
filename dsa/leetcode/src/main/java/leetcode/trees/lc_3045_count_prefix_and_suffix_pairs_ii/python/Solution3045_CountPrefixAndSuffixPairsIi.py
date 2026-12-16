# Problem: Count Prefix and Suffix Pairs II
# Approach: Concise Code | Rolling Hash | Storing prefix and suffix hashes
# Source: https://leetcode.com/problems/count-prefix-and-suffix-pairs-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3045_CountPrefixAndSuffixPairsIi:
    def countPrefixSuffixPairs(self, words: List[str]) -> int:
        cnt=0
        hashes=defaultdict(int)
        base=31
        MOD=int(1e9+7)
        for word in words:
            n=len(word)
            phash,shash=0,0 # prefix hash, suffix hash
            multiplier=1
            for i in range(n):
                pchar=ord(word[i])-ord('a')+1 # prefix char
                schar=ord(word[n-1-i])-ord('a')+1 # suffix char
                phash=(phash*base+pchar)%MOD
                shash=(shash+schar*multiplier)%MOD
                multiplier=(multiplier*base)%MOD
                if phash==shash and phash in hashes:cnt+=hashes[phash]
            hashes[phash]+=1
            # print(cnt,hashes)
        return cnt
