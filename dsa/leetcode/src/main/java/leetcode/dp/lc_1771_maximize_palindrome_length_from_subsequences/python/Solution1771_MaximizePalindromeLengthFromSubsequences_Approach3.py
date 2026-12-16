# Problem: Maximize Palindrome Length From Subsequences
# Approach: Python (Simple DP)
# Source: https://leetcode.com/problems/maximize-palindrome-length-from-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1771_MaximizePalindromeLengthFromSubsequences_Approach3:
    def longestPalindrome(self, word1, word2):
        word = word1 + word2 

        @lru_cache(None)
        def function(low,high):
            if low > high:
                return 0 

            if low == high:
                return 1 

            if word[low] == word[high]:
                return 2 + function(low+1,high-1)

            return max(function(low+1,high),function(low,high-1))


        max_val, word = 0, word1 + word2 

        for x in "abcdefghijklmnopqrstuvwxyz":
            i = word1.find(x)
            j = word2.rfind(x)

            if i != -1 and j != -1:
                max_val = max(max_val,function(i,j+len(word1)))

        return max_val
