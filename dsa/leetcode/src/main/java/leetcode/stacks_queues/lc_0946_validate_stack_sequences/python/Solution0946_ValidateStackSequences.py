# Problem: Validate Stack Sequences
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/validate-stack-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0946_ValidateStackSequences(object):
    def validateStackSequences(self, pushed, popped):
        i = 0
        stack = []
        for n in pushed:
            stack.append(n)
            while i < len(popped) and stack and popped[i] == stack[-1]:
                stack.pop()
                i += 1

        return not stack
