# Problem: Binary Tree Right Side View
# Approach: Python3   ||    dfs, recursion, 10 lines  ||    T/S: 94% /  99%
# Source: https://leetcode.com/problems/binary-tree-right-side-view/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0199_BinaryTreeRightSideView_Approach3:
    def rightSideView(self, root: TreeNode) -> list[int]:

        def dfs(node =root,level=1):
            if not node: return

            if len(ans) < level: 
                ans.append(node.val)
            dfs(node.right,level+1)         #  <--- right first
            dfs(node.left ,level+1)         #  <--- then left

            return

        ans =[]
        dfs()
        return ans
