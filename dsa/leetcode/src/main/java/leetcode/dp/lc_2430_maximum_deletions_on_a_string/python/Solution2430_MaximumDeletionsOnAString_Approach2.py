# Problem: Maximum Deletions on a String
# Approach: Quadratic Time Solution
# Source: https://leetcode.com/problems/maximum-deletions-on-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2430_MaximumDeletionsOnAString_Approach2:
    def deleteString(self, s: str) -> int:
        n = len(s)

        DP = [1] * n


        for i in range(n-2,-1,-1):
            substr = s[i:]
            # print(substr)
            for j in range(len(substr)//2):
                first_j_letters = substr[0:j+1]

                second_j_letters = substr[j+1:2*(j+1)]

                if first_j_letters == second_j_letters:
                    DP[i] = max(DP[i],
                                DP[i+j+1] + 1
                    )
                # print("\t",first_j_letters, second_j_letters)

        # print(DP)
        return DP[0]
