# Problem: Decremental String Concatenation
# Approach: Bottom-Up DP In Python with detailed explanation
# Source: https://leetcode.com/problems/decremental-string-concatenation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2746_DecrementalStringConcatenation:
    def minimizeConcatenatedLength(self, words: List[str]) -> int:
        # Set Max possible length of the words. Because each word can have max 50 characters and there would be 1000 words in the words array, so maximum possible lenght could be 50000, 50001 is edge value.
        # By doing so, we can avoid checking if the value is max or not (if we use MAX_INT, we should not add into it anymore when it is MAX), saving one operation. 
        MAX_POSSIBLE_VALUE = 50001 
        n = len(words)
        # dp[i][start][end] is minimum length of a string which  starts with words[i][0] and ends with words[i][-1].
        dp = [[[MAX_POSSIBLE_VALUE for i in range(26) ] for i in range(26) ] for i in range(n)]
        w1 = words[0]
        dp[0][toOrd(w1[0])][toOrd(w1[-1])] = len(w1) # Base case for the first words is always its length
        for i in range(1,n):
            # Loop through words from 1 - n
            first = toOrd(words[i][0]) 
            last = toOrd(words[i][-1])
            size = len(words[i])
            for s in range(26):
                for e in range(26):
                    # loop through 26 characters and calculate 2 case.
                    # 1: when the current word is appended into the previous word
                    dp[i][s][last] = min(dp[i][s][last], dp[i-1][s][e] + size - (e == first))
                    # 1: when the current word is prepended into the previous word
                    dp[i][first][e] = min(dp[i][first][e], dp[i-1][s][e] + size - (last == s))
        res = MAX_POSSIBLE_VALUE
        for s in range(26):
            # Find min value
            for e in range(26):
                res = min(res,dp[-1][s][e])
        return res




def toOrd(s):
    # return alphabet decimal value 0-25
    return ord(s) % 97
