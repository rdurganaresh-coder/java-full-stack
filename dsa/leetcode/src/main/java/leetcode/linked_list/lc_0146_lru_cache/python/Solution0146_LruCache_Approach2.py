# Problem: LRU Cache
# Approach: 【Video】doubly-linked list with Hash table solution
# Source: https://leetcode.com/problems/lru-cache/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# doubly-linked list
class Node:
    def __init__(self, key, val):
        self.key = key
        self.val = val
        self.prev = None
        self.next = None
