# Problem: Backspace String Compare
# Approach: 【Video】Give me 10 minutes - How we think about a solution - Python, JavaScript, Java, C++
# Source: https://leetcode.com/problems/backspace-string-compare/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0844_BackspaceStringCompare_Approach3:
    def backspaceCompare(self, s: str, t: str) -> bool:

        def remove_characters(s):
            stack = []
            for char in s:
                if char == '#' and stack:
                    stack.pop()
                elif char != '#':
                    stack.append(char)
            return stack

        return remove_characters(s) == remove_characters(t)
