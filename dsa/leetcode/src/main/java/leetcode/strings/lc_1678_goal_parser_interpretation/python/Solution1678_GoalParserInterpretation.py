# Problem: Goal Parser Interpretation
# Approach: Clean ✅ | Simple ✨ | Beats 97% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/goal-parser-interpretation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1678_GoalParserInterpretation:
    def interpret(self, command: str) -> str:
        s = ""
        b = ""
        for i in range(len(command)):
            if command[i] == "(" and command[i+1] == ")":
                s += "o"
            elif command[i] == "(" :
                b += "("
            elif command[i] == ")":
                b += ")"
            else:
                s += command[i]
        return s
