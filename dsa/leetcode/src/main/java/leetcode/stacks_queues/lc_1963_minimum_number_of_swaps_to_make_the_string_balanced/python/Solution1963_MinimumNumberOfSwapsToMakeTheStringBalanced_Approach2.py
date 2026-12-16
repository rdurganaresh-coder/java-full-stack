# Problem: Minimum Number of Swaps to Make the String Balanced
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach2:
    def minSwaps(self, s: str) -> int:
        stack_size = 0
        for ch in s:
            # If character is opening bracket, increment the stack size.
            if ch == "[":
                stack_size += 1
            else:
                # If the character is closing bracket, and we have an opening bracket, decrease
                # the stack size.
                if stack_size > 0:
                    stack_size -= 1
        return (stack_size + 1) // 2
