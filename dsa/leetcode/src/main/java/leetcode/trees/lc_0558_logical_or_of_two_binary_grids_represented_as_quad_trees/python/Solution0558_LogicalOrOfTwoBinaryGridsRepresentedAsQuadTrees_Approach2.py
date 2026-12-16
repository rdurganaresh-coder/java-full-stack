# Problem: Logical OR of Two Binary Grids Represented as Quad-Trees
# Approach: 558. Logical OR of Two Binary Grids Represented as Quad-Trees
# Source: https://leetcode.com/problems/logical-or-of-two-binary-grids-represented-as-quad-trees/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


"""
# Definition for a QuadTree node.
class Node:
    def __init__(self, val, isLeaf, topLeft, topRight, bottomLeft, bottomRight):
        self.val = val
        self.isLeaf = isLeaf
        self.topLeft = topLeft
        self.topRight = topRight
        self.bottomLeft = bottomLeft
        self.bottomRight = bottomRight
"""

class Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2:
    def intersect(self, quadTree1: 'Node', quadTree2: 'Node') -> 'Node':
        if (quadTree1.isLeaf and quadTree1.val) or (quadTree2.isLeaf and quadTree2.val):
            return Node(val=True, isLeaf=True, topLeft=None, topRight=None, bottomLeft=None, bottomRight=None)
        elif quadTree1.isLeaf and quadTree2.isLeaf:
            return Node(val=(quadTree1.val or quadTree2.val), isLeaf=True, topLeft=None, topRight=None, bottomLeft=None, bottomRight=None)
        elif not quadTree1.isLeaf and not quadTree2.isLeaf:
            topLeft = self.intersect(quadTree1.topLeft, quadTree2.topLeft)
            topRight = self.intersect(quadTree1.topRight, quadTree2.topRight)
            bottomLeft = self.intersect(quadTree1.bottomLeft, quadTree2.bottomLeft)
            bottomRight = self.intersect(quadTree1.bottomRight, quadTree2.bottomRight)
            leafCount = int(topLeft.isLeaf) + int(topRight.isLeaf) + int(bottomLeft.isLeaf) + int(bottomRight.isLeaf)
            if leafCount == 4:
                value = int(topLeft.val) + int(topRight.val) + int(bottomLeft.val) + int(bottomRight.val)
                if value == 0 or value == 4:
                    return Node(val=bool(value), isLeaf=True, topLeft=None, topRight=None, bottomLeft=None, bottomRight=None)

            return Node(val=None, isLeaf=False, topLeft=topLeft, topRight=topRight, bottomLeft=bottomLeft, bottomRight=bottomRight)
        elif quadTree1.isLeaf:
            return quadTree2
        else:
            return quadTree1
