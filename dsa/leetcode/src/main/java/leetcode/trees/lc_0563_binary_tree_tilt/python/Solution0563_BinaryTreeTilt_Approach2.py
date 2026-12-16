# Problem: Binary Tree Tilt
# Approach: Python 🔥 || DFS Postorder 🧠 || One Pass 😊 || Beginner Friendly ⛳️
# Source: https://leetcode.com/problems/binary-tree-tilt/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution0563_BinaryTreeTilt_Approach2(object):
    def findTilt(self, root):
        self.ans = 0

        def dfs(node):
            if not node:
                return 0

            left_sum = dfs(node.left)
            right_sum = dfs(node.right)

            self.ans += abs(left_sum - right_sum)

            return left_sum + right_sum + node.val

        dfs(root)
        return self.ans
