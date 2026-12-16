# Problem: Simplify Path
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/simplify-path/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0071_SimplifyPath_Approach2:
    def simplifyPath(self, path: str) -> str:
        stack = []

        for dir in path.split("/"):
            if dir == "" or dir == ".": continue
            if dir == "..":
                if stack: stack.pop()
            else:
                stack.append(dir)

        return "/" + "/".join(stack)
