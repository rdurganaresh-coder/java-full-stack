# Problem: Closest Nodes Queries in a Binary Search Tree
# Approach: Closest Nodes Queries in a Binary Search Tree
# Source: https://leetcode.com/problems/closest-nodes-queries-in-a-binary-search-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution2476_ClosestNodesQueriesInABinarySearchTree:

    def inOrder(self, root, sortedTree):
        if root:
            self.inOrder(root.left, sortedTree)
            sortedTree.append(root.val)
            self.inOrder(root.right, sortedTree)

    def closestNodes(self, root: Optional[TreeNode], queries: List[int]) -> List[List[int]]:
        sortedTree = []
        result = []
        self.inOrder(root, sortedTree)

        for i in queries:
            # Use binary search to find the closest indices
            idx = bisect_left(sortedTree, i)

            # Find the largest value smaller than or equal to the query
            if idx > 0 and (idx == len(sortedTree) or sortedTree[idx] > i):
                mini = sortedTree[idx - 1]
            elif idx < len(sortedTree) and sortedTree[idx] == i:
                mini = i
            else:
                mini = -1

            # Find the smallest value greater than or equal to the query
            if idx < len(sortedTree):
                maxi = sortedTree[idx]
            else:
                maxi = -1

            # Append the result for the current query
            result.append([mini, maxi])

        return result
