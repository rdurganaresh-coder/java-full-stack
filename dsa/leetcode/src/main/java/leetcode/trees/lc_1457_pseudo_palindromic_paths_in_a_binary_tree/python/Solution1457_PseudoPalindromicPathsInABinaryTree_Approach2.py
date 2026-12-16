# Problem: Pseudo-Palindromic Paths in a Binary Tree
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/pseudo-palindromic-paths-in-a-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2:
    def pseudoPalindromicPaths (self, root: TreeNode) -> int:
        def preorder(node, path):
            nonlocal count
            if node:
                # compute occurences of each digit 
                # in the corresponding register
                path = path ^ (1 << node.val)
                # if it's a leaf, check if the path is pseudo-palindromic
                if node.left is None and node.right is None:
                    # check if at most one digit has an odd frequency
                    if path & (path - 1) == 0:
                        count += 1
                else:                    
                    preorder(node.left, path)
                    preorder(node.right, path) 

        count = 0
        preorder(root, 0)
        return count
