# Problem: Remove Nth Node From End of List
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/remove-nth-node-from-end-of-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0019_RemoveNthNodeFromEndOfList_Approach3:
    def removeNthFromEnd(self, head: ListNode, n: int) -> ListNode:
        dummy = ListNode(0, head)
        left = dummy
        right = head

        while n > 0:
            right = right.next
            n -= 1

        while right:
            left = left.next
            right = right.next

        # delete
        left.next = left.next.next
        return dummy.next
