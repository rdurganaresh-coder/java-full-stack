# Problem: Maximum Product of Word Lengths
# Approach: [Easy Explaination] - Maximum Product of Word Lengths - Python - Bitmask
# Source: https://leetcode.com/problems/maximum-product-of-word-lengths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0318_MaximumProductOfWordLengths:
    def maxProduct(self, words: List[str]) -> int:
        #Solution2 (Optimal)
        ans = 0
        n = len(words)
        binary_rep = [0]*n
        for i in range(n):
            curr_word = words[i]
            for letter in curr_word:
                binary_rep[i] = binary_rep[i] | (1<<(ord(letter)-ord('a')))
            for j in range(i):
                if binary_rep[i] & binary_rep[j] == 0:
                    ans = max(ans, len(words[i])*len(words[j]))
        return ans
