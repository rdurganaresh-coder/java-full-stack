# Problem: Find Mode in Binary Search Tree
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/find-mode-in-binary-search-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0501_FindModeInBinarySearchTree_Approach3:
    def findMode(self, root: Optional[TreeNode]) -> List[int]:
        counter = defaultdict(int)
        queue = deque([root])

        while queue:
            node = queue.popleft()
            counter[node.val] += 1

            if node.left:
                queue.append(node.left)
            if node.right:
                queue.append(node.right)

        max_freq = max(counter.values())

        ans = []
        for key in counter:
            if counter[key] == max_freq:
                ans.append(key)

        return ans
