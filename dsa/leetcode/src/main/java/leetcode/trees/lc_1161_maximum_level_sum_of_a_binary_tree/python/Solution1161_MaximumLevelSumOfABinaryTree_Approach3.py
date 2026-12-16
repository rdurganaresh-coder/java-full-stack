# Problem: Maximum Level Sum of a Binary Tree
# Approach: DFS vs BFS|Beats 100%
# Source: https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/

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
class Solution1161_MaximumLevelSumOfABinaryTree_Approach3:
    def maxLevelSum(self, root: Optional[TreeNode]) -> int:
        idx, Sum=0, -inf
        q=deque()
        q.append(root)
        level=1
        while q:
            qz=len(q)
            curSum=0
            for i in range(qz):
                Node=q.popleft()
                curSum+=Node.val
                if Node.left: q.append(Node.left)
                if Node.right: q.append(Node.right)
            if curSum>Sum:
                idx, Sum=level, curSum
            level+=1
        return idx
