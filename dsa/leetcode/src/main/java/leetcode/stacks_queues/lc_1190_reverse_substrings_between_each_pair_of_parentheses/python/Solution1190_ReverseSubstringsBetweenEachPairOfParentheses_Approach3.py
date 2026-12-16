# Problem: Reverse Substrings Between Each Pair of Parentheses
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/reverse-substrings-between-each-pair-of-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3:
    def reverseParentheses(self, s: str) -> str:
        n = len(s)
        pair = [0] * n
        st = []
        for i in range(n):
            if s[i] == '(':
                st.append(i)
            elif s[i] == ')':
                j = st.pop()
                pair[i] = j
                pair[j] = i
        res = []
        i, dir = 0, 1
        while 0 <= i < n:
            if s[i] in '()':
                i = pair[i]
                dir = -dir
            else:
                res.append(s[i])
            i += dir
        return ''.join(res)
