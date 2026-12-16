# Problem: Remove Duplicates from Sorted List II
# Approach: [Beats 100% 🔥] | Easiest Explanation for Beginners 🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0082_RemoveDuplicatesFromSortedListIi_Approach1:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode(-1)
        dummy.next = head
        prev = dummy
        cur = head

        while cur and cur.next:
            if cur.val == cur.next.val:
                while cur.next and cur.val == cur.next.val:
                    cur = cur.next
                prev.next = cur.next  # Skip all duplicates
            else:
                prev = prev.next  # Move to next distinct node
            cur = cur.next

        return dummy.next
