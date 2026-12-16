# Problem: Second Minimum Node In a Binary Tree
# Approach: 🌟🪄 The Easiest Beginner-Friendly Guide to Finding the Second Minimum in a Binary Tree 🌳💡
# Source: https://leetcode.com/problems/second-minimum-node-in-a-binary-tree/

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
class Solution0671_SecondMinimumNodeInABinaryTree:
    def findSecondMinimumValue(self, root: Optional[TreeNode]) -> int:
        if not root.left:
            return -1

        nodes_queue = deque([root])
        second_min = float('inf')
        min_val = root.val

        while nodes_queue:
            current_node = nodes_queue.popleft()

            if current_node.left:
                nodes_queue.append(current_node.left)
                nodes_queue.append(current_node.right)

                if current_node.left.val > min_val:
                    second_min = min(second_min, current_node.left.val)

                if current_node.right.val > min_val:
                    second_min = min(second_min, current_node.right.val)

        return -1 if second_min == float('inf') else second_min
