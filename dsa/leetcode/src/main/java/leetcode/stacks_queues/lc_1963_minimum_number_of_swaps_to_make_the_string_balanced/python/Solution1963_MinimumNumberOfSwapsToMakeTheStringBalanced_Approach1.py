# Problem: Minimum Number of Swaps to Make the String Balanced
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach1:
    def minSwaps(self, s: str) -> int:
        stack = deque()
        unbalanced = 0
        for ch in s:
            # If an opening bracket is encountered, push it in the deque.
            if ch == "[":
                stack.append(ch)
            else:
                # If the deque is not empty, pop it.
                if stack:
                    stack.pop()
                # Otherwise increase the count of unbalanced brackets.
                else:
                    unbalanced += 1
        return (unbalanced + 1) // 2
