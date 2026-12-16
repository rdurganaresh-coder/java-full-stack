# Problem: Maximum Product of the Length of Two Palindromic Substrings
# Approach: Maximum Product of the Length of Two Palindromic Substrings
# Source: https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach1:
    def maxProduct(self, s: str) -> int:
        n = len(s)
        hlen = [0] * n
        center = right = 0

        # Manacher (odd radii only)
        for i in range(n):
            if i < right:
                hlen[i] = min(right - i, hlen[2 * center - i])
            while (0 <= i - 1 - hlen[i]
                   and i + 1 + hlen[i] < n
                   and s[i - 1 - hlen[i]] == s[i + 1 + hlen[i]]):
                hlen[i] += 1
            if right < i + hlen[i]:
                center, right = i, i + hlen[i]

        prefix = [0] * n
        suffix = [0] * n

        # place maximal odd palindromes
        for i in range(n):
            prefix[i + hlen[i]] = max(prefix[i + hlen[i]], 2 * hlen[i] + 1)
            suffix[i - hlen[i]] = max(suffix[i - hlen[i]], 2 * hlen[i] + 1)

        # expand shorter concentric candidates (length decreases by 2)
        for i in range(1, n):
            prefix[n - i - 1] = max(prefix[n - i - 1], prefix[n - i] - 2)
            suffix[i] = max(suffix[i], suffix[i - 1] - 2)

        # prefix / suffix maxima
        for i in range(1, n):
            prefix[i] = max(prefix[i - 1], prefix[i])
            suffix[n - i - 1] = max(suffix[n - i - 1], suffix[n - i])

        return max(prefix[i - 1] * suffix[i] for i in range(1, n))
