# Problem: Logical OR of Two Binary Grids Represented as Quad-Trees
# Approach: Recursive Merge Solution
# Source: https://leetcode.com/problems/logical-or-of-two-binary-grids-represented-as-quad-trees/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3:
    def intersect(self, quadTree1: 'Node', quadTree2: 'Node') -> 'Node':
        def is_one_leaf(node):
            return (node.topLeft.val == node.topRight.val == node.bottomLeft.val == node.bottomRight.val) and \
                node.topLeft.isLeaf and \
                node.topRight.isLeaf and \
                node.bottomLeft.isLeaf and \
                node.bottomRight.isLeaf

        def merge(qt1, qt2):
            # if either one is leaf and val == 1, return leaf node with 1
            if (qt1.isLeaf and qt1.val == 1) or (qt2.isLeaf and qt2.val == 1):
                return Node(val=1, isLeaf=True)
            # if both are leaf and val == 0, return leaf node with 0
            if (qt1.isLeaf and qt1.val == 0) and (qt2.isLeaf and qt2.val == 0):
                return Node(val=0, isLeaf=True)

            # merge two trees otherwise
            root = Node(val=1, isLeaf=False)
            root.topLeft = merge(qt1.topLeft if qt1.topLeft else qt1, qt2.topLeft if qt2.topLeft else qt2)
            root.topRight = merge(qt1.topRight if qt1.topRight else qt1, qt2.topRight if qt2.topRight else qt2)
            root.bottomLeft = merge(qt1.bottomLeft if qt1.bottomLeft else qt1, qt2.bottomLeft if qt2.bottomLeft else qt2)
            root.bottomRight = merge(qt1.bottomRight if qt1.bottomRight else qt1, qt2.bottomRight if qt2.bottomRight else qt2)

            # if all children are leaf and have same val, return a single big leaf
            if is_one_leaf(root):
                return Node(val=root.topLeft.val, isLeaf=True)
            return root

        return merge(quadTree1, quadTree2)
