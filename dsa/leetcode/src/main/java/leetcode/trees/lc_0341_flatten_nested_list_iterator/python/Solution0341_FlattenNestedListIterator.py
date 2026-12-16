# Problem: Flatten Nested List Iterator
# Approach: 【Video】Give me 10 minutes - How we think about a solution - Python, Javascript, Java, C++
# Source: https://leetcode.com/problems/flatten-nested-list-iterator/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class NestedIterator:
    def __init__(self, nestedList: [NestedInteger]):
        self.stack = []
        # Add the nestedList to the stack in reverse order
        for i in range(len(nestedList) - 1, -1, -1):
            self.stack.append(nestedList[i])        

    def next(self) -> int:
        return self.stack.pop().getInteger()        

    def hasNext(self) -> bool:
        # Flatten the list by popping elements from the stack until we find an integer
        while self.stack:
            current = self.stack[-1]
            if current.isInteger():
                return True

            # If it's a list, pop it and push its elements in reverse order
            self.stack.pop()
            nested_list = current.getList()
            for i in range(len(nested_list) - 1, -1, -1):
                self.stack.append(nested_list[i])

        return False
