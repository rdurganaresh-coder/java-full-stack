# Problem: Pseudo-Palindromic Paths in a Binary Tree
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/pseudo-palindromic-paths-in-a-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1:
    def pseudoPalindromicPaths (self, root: TreeNode) -> int:
        count = 0

        stack = [(root, 0) ]
        while stack:
            node, path = stack.pop()
            if node is not None:
                # compute occurences of each digit 
                # in the corresponding register
                path = path ^ (1 << node.val)
                # if it's a leaf, check if the path is pseudo-palindromic
                if node.left is None and node.right is None:
                    # check if at most one digit has an odd frequency
                    if path & (path - 1) == 0:
                        count += 1
                else:
                    stack.append((node.right, path))
                    stack.append((node.left, path))

        return count
