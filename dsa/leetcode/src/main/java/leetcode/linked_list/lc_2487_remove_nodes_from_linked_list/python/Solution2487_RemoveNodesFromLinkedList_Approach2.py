# Problem: Remove Nodes From Linked List
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/remove-nodes-from-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2487_RemoveNodesFromLinkedList_Approach2:
    def removeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # Base case, reached end of the list
        if head is None or head.next is None:
            return head

        # Recursive call
        next_node = self.removeNodes(head.next)

        # If the next node has greater value than head, delete the head
        # Return next node, which removes the current head and 
        # makes next the new head
        if head.val < next_node.val:
            return next_node

        # Keep the head
        head.next = next_node
        return head
