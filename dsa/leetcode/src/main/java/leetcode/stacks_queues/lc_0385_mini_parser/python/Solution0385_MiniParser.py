# Problem: Mini Parser
# Approach: Stop Overthinking Mini Parser — Here's the Simple Stack Approach
# Source: https://leetcode.com/problems/mini-parser/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0385_MiniParser:
    def deserialize(self, s: str) -> NestedInteger:
        if s[0] != "[":
            return NestedInteger(int(s))

        stack = []
        num = ""

        for ch in s:
            if ch == "[":
                stack.append(NestedInteger())

            elif ch == ",":
                if num:
                    stack[-1].add(NestedInteger(int(num)))
                    num = ""

            elif ch == "]":
                if num:
                    stack[-1].add(NestedInteger(int(num)))
                    num = ""

                temp = stack.pop()
                result = temp

                if stack:
                    stack[-1].add(temp)

            else:
                num += ch

        return result
