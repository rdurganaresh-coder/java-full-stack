# Problem: K-th Largest Perfect Subtree Size in Binary Tree
# Approach: Min Heap  + post-order Traversal Sol.  O(NlogK) - (DFS) 
# Source: https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach3:
    def postorder(self, root, heap, k):
        if(root == None):
            return 0
        left = self.preorder(root.left, heap, k)
        right = self.preorder(root.right, heap, k)

        if(left == right):
            totalNodes = left + right + 1
            if(len(heap) == k):
                val = heap[0]
                if(val < totalNodes):
                    heappop(heap)
                    heappush(heap,totalNodes)
            else:
                heappush(heap,totalNodes)
            return totalNodes
        return -1

    def kthLargestPerfectSubtree(self, root: Optional[TreeNode], k: int) -> int:
        minHeap = []
        self.postorder(root, minHeap, k)
        if(len(minHeap) < k):
            return -1
        else:
            minHeap = sorted(minHeap,reverse=True)
            return minHeap[k-1]
