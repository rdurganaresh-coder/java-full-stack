# Problem: Cousins in Binary Tree
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏
# Source: https://leetcode.com/problems/cousins-in-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution0993_CousinsInBinaryTree_Approach1:
    def isCousins(self, root: TreeNode, x: int, y: int) -> bool:
        if not root:
            return False

        q = deque([root])

        while q:
            level_size = len(q)
            found_x = found_y = False

            for _ in range(level_size):
                current = q.popleft()

                # Check if x and y are siblings
                if current.left and current.right:
                    if (current.left.val == x and current.right.val == y) or \
                       (current.left.val == y and current.right.val == x):
                        return False

                # Check for x and y at the current level
                if current.left:
                    q.append(current.left)
                    if current.left.val == x:
                        found_x = True
                    if current.left.val == y:
                        found_y = True

                if current.right:
                    q.append(current.right)
                    if current.right.val == x:
                        found_x = True
                    if current.right.val == y:
                        found_y = True

            # If both are found at the same level and not siblings, they are cousins
            if found_x and found_y:
                return True

            # If one is found but not the other, they are not cousins
            if found_x or found_y:
                return False

        return False
