# Problem: Score of Parentheses
# Approach: God is Great 484
# Source: https://leetcode.com/problems/score-of-parentheses/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0856_ScoreOfParentheses_Approach3:
    def scoreOfParentheses(self, s: str) -> int:
        score_stack = [0] 

        for parentheses in s:
            if parentheses == "(":
                score_stack.append(0)
            elif score_stack:
                last_score = score_stack.pop() 
                score_stack[-1] += max(1, last_score * 2)

        return score_stack[-1]
