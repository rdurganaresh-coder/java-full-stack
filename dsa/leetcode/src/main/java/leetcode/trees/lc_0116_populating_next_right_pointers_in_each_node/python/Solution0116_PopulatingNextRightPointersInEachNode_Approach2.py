# Problem: Populating Next Right Pointers in Each Node
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏
# Source: https://leetcode.com/problems/populating-next-right-pointers-in-each-node/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for a Node.
class Node:
    def __init__(self, val=0, left=None, right=None, next=None):
        self.val = val
        self.left = left
        self.right = right
        self.next = next

class Solution0116_PopulatingNextRightPointersInEachNode_Approach2:
    def connect(self, root: 'Node') -> 'Node':
        if not root:
            return None

        leftMost = root

        while leftMost.left:
            currNode = leftMost

            while currNode:
                currNode.left.next = currNode.right
                if currNode.next:
                    currNode.right.next = currNode.next.left
                currNode = currNode.next

            leftMost = leftMost.left

        return root
