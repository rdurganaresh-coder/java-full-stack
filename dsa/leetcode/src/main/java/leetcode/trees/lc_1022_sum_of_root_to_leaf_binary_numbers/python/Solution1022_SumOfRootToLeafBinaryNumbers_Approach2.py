# Problem: Sum of Root To Leaf Binary Numbers
# Approach: Python3 ||  dfs  || T/S: 99% / 79%
# Source: https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1022_SumOfRootToLeafBinaryNumbers_Approach2:
    def sumRootToLeaf(self, root: TreeNode) -> int:

        def dfs(node: TreeNode, n = 0)-> None:
            if not node: return

            n = 2 * n + node.val
            if not node.left and not node.right:
                self.ans+= n
                return

            dfs(node.left , n)
            dfs(node.right, n)
            return


        self.ans = 0
        dfs(root)
        return self.ans
