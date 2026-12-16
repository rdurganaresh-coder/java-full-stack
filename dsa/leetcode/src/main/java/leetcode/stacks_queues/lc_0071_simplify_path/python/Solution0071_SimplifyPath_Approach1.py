# Problem: Simplify Path
# Approach: 【Video】Stack Solution
# Source: https://leetcode.com/problems/simplify-path/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0071_SimplifyPath_Approach1:
    def simplifyPath(self, path: str) -> str:
        components = path.split("/")
        st = []

        for comp in components:
            if comp == "" or comp == ".":
                continue

            if comp == "..":
                if st:
                    st.pop()
            else:
                st.append(comp)

        return "/" + "/".join(st)
