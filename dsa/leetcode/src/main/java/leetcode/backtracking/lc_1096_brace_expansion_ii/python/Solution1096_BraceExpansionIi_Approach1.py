# Problem: Brace Expansion II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/brace-expansion-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1096_BraceExpansionIi_Approach1:
    def braceExpansionII(self, expression: str) -> List[str]:
        idx = 0
        n = len(expression)

        def is_letter(c: str) -> bool:
            return "a" <= c <= "z"

        # Recursive descent parser
        def expr() -> set:
            nonlocal idx
            ret = set()
            while True:
                # Take the union with the result of term()
                ret |= term()
                # Continue if a comma is matched; otherwise, stop matching
                if idx < n and expression[idx] == ",":
                    idx += 1
                    continue
                else:
                    break
            return ret

        # term -> item | item term
        def term() -> set:
            nonlocal idx
            # Initialize an empty set and take its Cartesian product with subsequent results
            ret = {""}
            # An item starts with { or a lowercase letter; continue matching only when this condition is met
            while idx < n and (
                expression[idx] == "{" or is_letter(expression[idx])
            ):
                sub = item()
                tmp = set()
                for left in ret:
                    for right in sub:
                        tmp.add(left + right)
                ret = tmp
            return ret

        # item -> letter | { expr }
        def item() -> set:
            nonlocal idx
            ret = set()
            if expression[idx] == "{":
                idx += 1
                ret = expr()
            else:
                ret = {expression[idx]}
            idx += 1
            return ret

        ret = expr()
        return sorted(list(ret))
