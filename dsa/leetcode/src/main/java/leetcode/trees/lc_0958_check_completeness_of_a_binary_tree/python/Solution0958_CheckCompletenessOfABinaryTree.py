# Problem: Check Completeness of a Binary Tree
# Approach:  🌳Check Completeness of a Binary Tree | BFS vs DFS Explained with Visualization
# Source: https://leetcode.com/problems/check-completeness-of-a-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution0958_CheckCompletenessOfABinaryTree:
    def isCompleteTree(self, root):
        if root is None:
            return True

        q = deque([root])
        past = False

        while q:
            curr = q.popleft()

            if curr is None:
                past = True
            else:
                if past:
                    return False

                q.append(curr.left)
                q.append(curr.right)

        return True
