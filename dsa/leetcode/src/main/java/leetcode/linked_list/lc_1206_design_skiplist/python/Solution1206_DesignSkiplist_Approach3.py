# Problem: Design Skiplist
# Approach: Design Skiplist — Probabilistic Data Structure Design & Logarithmic Search Optimization.
# Source: https://leetcode.com/problems/design-skiplist/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Node:
    def __init__(self, val, next=None, down=None):
        self.val = val
        self.next = next
        self.down = down

class Skiplist:
    def __init__(self):
        self.head = Node(-inf)  # top-left sentinel

    def coin_flip(self):
        return random.random() < 0.5 # probability of promoting a node

    def search(self, target):
        curr = self.head

        while curr:
            while curr.next and curr.next.val < target:
                curr = curr.next

            if curr.next and curr.next.val == target:
                return True
            curr = curr.down
        return False


    def add(self, num: int) -> None:
        stack = []
        curr = self.head

        # Step 1: walk down, saving predecessors
        while curr:
            while curr.next and curr.next.val < num:
                curr = curr.next
            stack.append(curr)
            curr = curr.down

        # Step 2: insert at bottom
        down_node = None
        promote = True

        while promote and stack:
            prev = stack.pop()
            new_node = Node(num, prev.next, down_node)
            prev.next = new_node
            down_node = new_node
            promote = self.coin_flip()

        # Step 3: create new top level if needed
        if promote:
            new_head = Node(-inf)
            new_head.down = self.head
            new_head.next = Node(num, None, down_node)
            self.head = new_head



    def erase(self, num: int) -> bool:
        res = False
        curr = self.head

        while curr:
            while curr.next and curr.next.val < num:
                curr = curr.next

            if curr.next and curr.next.val == num:
                curr.next = curr.next.next
                res = True

            curr = curr.down
        return res
