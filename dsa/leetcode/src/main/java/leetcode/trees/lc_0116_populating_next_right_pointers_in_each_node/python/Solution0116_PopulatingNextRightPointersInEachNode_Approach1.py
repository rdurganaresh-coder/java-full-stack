# Problem: Populating Next Right Pointers in Each Node
# Approach: [BFS🔥] | Easiest Explanation and Cod🌲| Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/populating-next-right-pointers-in-each-node/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0116_PopulatingNextRightPointersInEachNode_Approach1:
    def connect(self, root: 'Node') -> 'Node':
        if not root:
            return root

        from collections import deque
        q = deque([root])

        while q:
            size = len(q)
            for i in range(size):
                node = q.popleft()
                if i < size - 1:
                    node.next = q[0]
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)

        return root
