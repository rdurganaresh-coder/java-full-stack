# Problem: Rotate List
# Approach: 【Video】Find new head
# Source: https://leetcode.com/problems/rotate-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0061_RotateList_Approach1:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:

        if not head:
            return head

        length = 1
        dummy = head

        while dummy.next:
            dummy = dummy.next
            length += 1

        position = k % length
        if position == 0:
            return head

        current = head

        for _ in range(length - position - 1):
            current = current.next

        new_head = current.next
        current.next = None
        dummy.next = head

        return new_head
