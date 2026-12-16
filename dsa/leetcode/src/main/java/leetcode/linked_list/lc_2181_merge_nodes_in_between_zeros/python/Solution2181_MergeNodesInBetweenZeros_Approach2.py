# Problem: Merge Nodes in Between Zeros
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/merge-nodes-in-between-zeros/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2181_MergeNodesInBetweenZeros_Approach2:
    def mergeNodes(self, head):
        # Start with the first non-zero value.
        head = head.next
        if not head:
            return head

        # Initialize a dummy head node.
        temp = head
        sum = 0
        while temp.val != 0:
            sum += temp.val
            temp = temp.next

        # Store the sum in head's value.
        head.val = sum
        # Store head's next node as the recursive result for temp node.
        head.next = self.mergeNodes(temp)
        return head
