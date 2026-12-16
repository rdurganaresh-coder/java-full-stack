# Problem: Evaluate the Bracket Pairs of a String
# Approach: Evaluate Bracket Pairs | Hash Table + String Parsing | Regex | Beats 100%
# Source: https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1807_EvaluateTheBracketPairsOfAString_Approach2:

    def evaluate(self, s: str, knowledge: List[List[str]]) -> str:

        d = dict(knowledge)

        return re.sub(r"\((\w+)\)", lambda m: d.get(m[1], "?"), s)
