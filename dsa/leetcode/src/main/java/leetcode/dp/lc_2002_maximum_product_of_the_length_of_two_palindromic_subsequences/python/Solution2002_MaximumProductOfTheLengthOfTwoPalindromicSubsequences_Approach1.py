# Problem: Maximum Product of the Length of Two Palindromic Subsequences
# Approach: python backtracking with bitmask precomputations and pruning
# Source: https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1:
    def maxProduct(self, s: str) -> int:
        max_product = 0

        # precompute palindrome lengths of size 2^N 
        # (iterate thru mask from 0 to 2^N - 1, if mask is a palindrome, store its length else 0)
        def get_pal_len(mask, s):
            # Create the subsequence using bits set in the mask
            sub = "".join(s[i] for i in range(len(s)) if (mask >> i) & 1)

            # Return length if it's a palindrome, otherwise 0
            return len(sub) if sub == sub[::-1] else 0

        n = len(s)
        # Stores length at index 'mask'
        pal_lengths = [get_pal_len(mask, s) for mask in range(1 << n)]


        def backtrack(s, idx, sub1, sub2):
            nonlocal max_product

            # base case: reached the end, both are disjoint and palindromes
            if idx == len(s) and sub1 & sub2 == 0 and pal_lengths[sub1] > 0 and pal_lengths[sub2] > 0:
                max_product = max(max_product,  pal_lengths[sub1] * pal_lengths[sub2])
                return

            sub_1_len = sub1.bit_count()
            sub_2_len = sub2.bit_count()
            remaining_chars = len(s) - idx

            # pruning condition 1: Cannot form non-empty subsequences
            if ((sub_1_len == 0 and remaining_chars == 0) or 
                (sub_2_len == 0 and remaining_chars == 0)):
                return

            # pruning condition 2: upper bound
            # max. possible prod given total available chars
            total = sub_1_len + sub_2_len + remaining_chars
            max_possible = (total // 2) * (total - total // 2)  # floor * ceil
            if max_possible <= max_product:
                return

            if idx < len(s):
                # 3 cases: add to sub1, add to sub2, or skip
                sub1 ^= (1 << idx)
                backtrack(s, idx + 1, sub1, sub2)
                sub1 ^= (1 << idx)

                sub2 ^= (1 << idx)
                backtrack(s, idx + 1, sub1, sub2)
                sub2 ^= (1 << idx)

                backtrack(s, idx + 1, sub1, sub2)

        backtrack(s, 0, 0, 0)
        return max_product
