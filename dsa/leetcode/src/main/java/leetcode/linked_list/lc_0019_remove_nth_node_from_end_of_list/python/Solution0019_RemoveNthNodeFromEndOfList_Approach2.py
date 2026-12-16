# Problem: Remove Nth Node From End of List
# Approach: [Beats 100%🔥] | One Pass Solution 🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/remove-nth-node-from-end-of-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0019_RemoveNthNodeFromEndOfList_Approach2:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        ptr = temp = head
        for _ in range(n):
            ptr = ptr.next

        if not ptr:
            return head.next

        while ptr.next:
            ptr = ptr.next
            temp = temp.next

        temp.next = temp.next.next
        return head
