# Problem: Vertical Order Traversal of a Binary Tree
# Approach: Simple Solution Beats 100%.
# Source: https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/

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
class Solution0987_VerticalOrderTraversalOfABinaryTree_Approach2:
    def verticalTraversal(self, root: Optional[TreeNode]) -> List[List[int]]:
        mapp = defaultdict(list)
        que = deque([(root,0,0)]) # root,rows,cols
        while que:
            for i in range(len(que)):
                node,row,col = que.popleft()
                mapp[col].append((row,node.val))
                if node.left:
                    que.append((node.left,row+1,col-1))
                if node.right:
                    que.append((node.right,row+1,col+1))
        result = []
        for col in sorted(mapp.keys()):
            nodes = sorted(mapp[col])
            result.append([val for i,val in nodes])
        return result
