# Problem: Count Prefix and Suffix Pairs I
# Approach: Beats100% Simple | Trie 2 methods Detailed Solution 
# Source: https://leetcode.com/problems/count-prefix-and-suffix-pairs-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3042_CountPrefixAndSuffixPairsI_Approach3:
    def isPrefixAndSuffix(self, str1: str, str2: str) -> bool:
        n1, n2 = len(str1), len(str2)
        if n1 > n2:
            return False
        return str2[:n1] == str1 and str2[-n1:] == str1

    def countPrefixSuffixPairs(self, words: List[str]) -> int:
        n = len(words)
        count = 0
        for i in range(n):
            for j in range(i + 1, n):
                if self.isPrefixAndSuffix(words[i], words[j]):
                    count += 1
        return count
