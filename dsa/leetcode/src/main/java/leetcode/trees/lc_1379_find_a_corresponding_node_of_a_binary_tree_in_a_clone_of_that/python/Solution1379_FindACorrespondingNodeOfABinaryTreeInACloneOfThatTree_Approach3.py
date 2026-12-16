# Problem: Find a Corresponding Node of a Binary Tree in a Clone of That Tree
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3:
    def getTargetCopy(self, original: TreeNode, cloned: TreeNode, target: TreeNode) -> TreeNode:
        queue_o = deque([original,])
        queue_c = deque([cloned,])

        while queue_o:
            node_o = queue_o.popleft()
            node_c = queue_c.popleft()

            if node_o is target:
                return node_c

            if node_o:
                queue_o.append(node_o.left)
                queue_o.append(node_o.right)

                queue_c.append(node_c.left)
                queue_c.append(node_c.right)
