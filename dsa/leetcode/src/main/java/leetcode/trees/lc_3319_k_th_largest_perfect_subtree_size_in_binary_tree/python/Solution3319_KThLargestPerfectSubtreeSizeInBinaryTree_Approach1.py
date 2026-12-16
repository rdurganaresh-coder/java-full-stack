# Problem: K-th Largest Perfect Subtree Size in Binary Tree
# Approach: 3319. K-th Largest Perfect Subtree Size in Binary Tree
# Source: https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach1:
    def kthLargestPerfectSubtree(self, root: Optional[TreeNode], k: int) -> int:
        arr = []
        def dfs(root):
            if not root:
                return 0
            left_h = dfs(root.left)
            right_h = dfs(root.right)
            if left_h!=right_h or left_h==-1 or right_h==-1:
                return -1
            arr.append(left_h+1)
            return left_h+1
        dfs(root)
        if k>len(arr):
            return -1
        arr.sort()
        return (1<<arr[-k])-1
