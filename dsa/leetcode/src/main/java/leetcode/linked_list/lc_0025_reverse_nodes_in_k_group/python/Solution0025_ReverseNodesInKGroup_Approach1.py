# Problem: Reverse Nodes in k-Group
# Approach: 【Video】Recursive pattern + Bonus coding with iterative pattern
# Source: https://leetcode.com/problems/reverse-nodes-in-k-group/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0025_ReverseNodesInKGroup_Approach1:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        if not head:
            return None

        tail = head

        for _ in range(k):
            if not tail:
                return head
            tail = tail.next

        def reverse(cur, end):
            prev = None

            while cur != end:
                next = cur.next
                cur.next = prev
                prev = cur
                cur = next

            return prev      

        new_head = reverse(head, tail)
        head.next = self.reverseKGroup(tail, k)

        return new_head
