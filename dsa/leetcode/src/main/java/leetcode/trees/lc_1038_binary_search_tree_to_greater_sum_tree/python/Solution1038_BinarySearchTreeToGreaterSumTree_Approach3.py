# Problem: Binary Search Tree to Greater Sum Tree
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1038_BinarySearchTreeToGreaterSumTree_Approach3:
    def bstToGst(self, root: TreeNode) -> TreeNode:
        node_sum = 0
        st = []
        node = root

        while st or node is not None:

            while node is not None:
                st.append(node)
                node = node.right
            # Store the top value of stack in node and pop it.
            node = st.pop()

            # Update value of node.
            node_sum += node.val
            node.val = node_sum

            # Move to the left child of node.
            node = node.left
        return root
