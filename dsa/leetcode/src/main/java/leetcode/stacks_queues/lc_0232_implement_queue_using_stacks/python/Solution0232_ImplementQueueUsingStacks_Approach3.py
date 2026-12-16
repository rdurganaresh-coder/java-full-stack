# Problem: Implement Queue using Stacks
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/implement-queue-using-stacks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class MyQueue:
    
    def __init__(self):
        self.append_stack = []
        self.inverted_stack = []

    def push(self, x: int) -> None:
        self.append_stack.append(x)

    def pop(self) -> int:
        if not self.inverted_stack:
            while self.append_stack:
                self.inverted_stack.append(self.append_stack.pop())
        return self.inverted_stack.pop()

    def peek(self) -> int:
        if not self.inverted_stack:
            while self.append_stack:
                self.inverted_stack.append(self.append_stack.pop())
        return self.inverted_stack[-1]

    def empty(self) -> bool:
        return not (self.append_stack or self.inverted_stack)
