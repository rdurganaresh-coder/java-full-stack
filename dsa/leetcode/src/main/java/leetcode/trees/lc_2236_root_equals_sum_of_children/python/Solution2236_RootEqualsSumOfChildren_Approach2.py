# Problem: Root Equals Sum of Children
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/root-equals-sum-of-children/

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
class Solution2236_RootEqualsSumOfChildren_Approach2:
    def checkTree(self, root):
        root_val = root.val
        left_val = root.left.val
        right_val = root.right.val

        return root_val == (right_val + left_val)
