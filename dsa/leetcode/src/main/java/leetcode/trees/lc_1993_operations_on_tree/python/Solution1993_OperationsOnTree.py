# Problem: Operations on Tree
# Approach: Tree approach
# Source: https://leetcode.com/problems/operations-on-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class LockingTree:

    def __init__(self, parent: List[int]):
        self.parent = {}
        self.child = {}
        self.locks = {} # node -> user
        for i, p in enumerate(parent):
            self.parent[i] = p
            if p not in self.child:
                self.child[p] = []
            self.child[p].append(i)

    def lock(self, num: int, user: int) -> bool:
        if num not in self.locks:
            self.locks[num] = user
            return True
        return False

    def unlock(self, num: int, user: int) -> bool:
        if num not in self.locks:
            return False
        if self.locks[num] != user:
            return False
        del self.locks[num]
        return True

    def upgrade(self, num: int, user: int) -> bool:
        n = num
        while n != -1:
            if n in self.locks:
                return False
            n = self.parent[n]

        isChildLocked = False

        q = []

        if num in self.child:
            for c in self.child[num]:
                q.append(c)

        while q:
            n = q.pop(0)
            if n in self.locks:
                isChildLocked = True
                del self.locks[n]
            if n in self.child:
                for c in self.child[n]:
                    q.append(c)

        if isChildLocked:
            self.locks[num] = user
            return True

        return False


# Your LockingTree object will be instantiated and called as such:
# obj = LockingTree(parent)
# param_1 = obj.lock(num,user)
# param_2 = obj.unlock(num,user)
# param_3 = obj.upgrade(num,user)
