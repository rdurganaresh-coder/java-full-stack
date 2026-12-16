# Problem: Count Nodes Equal to Average of Subtree
# Approach: ᯓ★ Pookie POTD! • Animated  ⚡︎ dry run of Postorder DFS • Tracking subtree sum, count! ✈︎
# Source: https://leetcode.com/problems/count-nodes-equal-to-average-of-subtree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2265_CountNodesEqualToAverageOfSubtree_Approach2:
    def averageOfSubtree(self, root):
        self.count = 0

        def trav(node):
            if node is None:
                return (0, 0)

            leftSum, leftCount = trav(node.left)
            rightSum, rightCount = trav(node.right)

            subtreeSum = leftSum + rightSum + node.val
            subtreeCount = leftCount + rightCount + 1

            if subtreeSum // subtreeCount == node.val:
                self.count += 1

            return (subtreeSum, subtreeCount)

        trav(root)
        return self.count
