# Problem: Number of Changing Keys
# Approach: ✨ Clean & Simple | 📘 Easy Explanations | ⚡ 100% Efficiency | 🧠 Beginner-Friendly
# Source: https://leetcode.com/problems/number-of-changing-keys/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3019_NumberOfChangingKeys_Approach1:
    def countKeyChanges(self, s: str) -> int:
        changes = 0
        s = s.lower()
        for i in range(len(s) - 1):
            if s[i] != s[i + 1]:
                changes += 1

        return changes
