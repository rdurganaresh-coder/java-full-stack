# Problem: Letter Case Permutation
# Approach: 💯✅Understanding The Recursion Logic✅🚀& Problem pattern🔥✔| JAVA 🍵| PYTHON🐍 | C++ ©| JAVASCRIPT✔
# Source: https://leetcode.com/problems/letter-case-permutation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0784_LetterCasePermutation:
    def letterCasePermutation(self, s: str) -> List[str]:
        result = []
        self.backtrack("", s, result)
        return result

    def backtrack(self, output: str, input_str: str, result: List[str]) -> None:
        if not input_str:
            result.append(output)
            return
        c = input_str[0]
        remaining = input_str[1:]
        if c.isdigit():
            self.backtrack(output + c, remaining, result)
        else:
            self.backtrack(output + c.lower(), remaining, result)
            self.backtrack(output + c.upper(), remaining, result)
