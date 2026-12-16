# Problem: Path Sum
# Approach: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
# Source: https://leetcode.com/problems/path-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0112_PathSum_Approach2:
    def hasPathSum(self, root: TreeNode, targetSum: int) -> bool:
        if not root:
            return False

        # Subtract current node's value from targetSum
        targetSum -= root.val

        # Check if it's a leaf node and targetSum becomes zero
        if not root.left and not root.right:
            return targetSum == 0

        # Recursively check left and right subtrees
        return self.hasPathSum(root.left, targetSum) or self.hasPathSum(root.right, targetSum)
