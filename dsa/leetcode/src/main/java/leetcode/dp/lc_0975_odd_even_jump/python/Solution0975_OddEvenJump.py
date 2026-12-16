# Problem: Odd Even Jump
# Approach: Beats 60%🔥🔥Detailed Explanation✅✅ Monotonic Stack🧠🧠TC: O(N LogN)⚡️⚡️
# Source: https://leetcode.com/problems/odd-even-jump/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0975_OddEvenJump:
    def oddEvenJumps(self, A):
        n = len(A)
        next_higher, next_lower = [0] * n, [0] * n

        # Compute next_higher using sorted values and monotonic stack
        stack = []
        for a, i in sorted([a, i] for i, a in enumerate(A)):
            while stack and stack[-1] < i:
                next_higher[stack.pop()] = i
            stack.append(i)

        # Compute next_lower using sorted negative values and monotonic stack
        stack = []
        for a, i in sorted([-a, i] for i, a in enumerate(A)):
            while stack and stack[-1] < i:
                next_lower[stack.pop()] = i
            stack.append(i)

        # DP arrays to track valid paths
        higher, lower = [0] * n, [0] * n
        higher[-1] = lower[-1] = 1  # Last index is always reachable

        for i in range(n - 1)[::-1]:
            higher[i] = lower[next_higher[i]] if next_higher[i] else 0
            lower[i] = higher[next_lower[i]] if next_lower[i] else 0

        return sum(higher)
