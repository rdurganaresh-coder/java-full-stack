# Problem: Remove Nth Node From End of List
# Approach: 【Video】Using distance between two pointers
# Source: https://leetcode.com/problems/remove-nth-node-from-end-of-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0019_RemoveNthNodeFromEndOfList_Approach1:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        res = ListNode(0, head)
        dummy = res

        for _ in range(n):
            head = head.next

        while head:
            head = head.next
            dummy = dummy.next

        dummy.next = dummy.next.next

        return res.next
