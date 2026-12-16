# Problem: Delete Node in a Linked List
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/delete-node-in-a-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0237_DeleteNodeInALinkedList_Approach1:
    def deleteNode(self, node):
        # Overwrite data of next node on current node.
        node.val = node.next.val
        # Make current node point to next of next node.
        node.next = node.next.next
