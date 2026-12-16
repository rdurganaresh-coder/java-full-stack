# Problem: Delete Node in a Linked List
# Approach: Beats 100% 🔥|| Smart Solution 😎|| Notes++ || Java ,C++,Python O(1)
# Source: https://leetcode.com/problems/delete-node-in-a-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0237_DeleteNodeInALinkedList_Approach2:
    def deleteNode(self, node: 'ListNode') -> None:
        if not node or not node.next:
            return  # Edge case: last node can't be deleted this way

        node.val = node.next.val  # Copy next node's value
        node.next = node.next.next  # Skip the next node, effectively deleting it
