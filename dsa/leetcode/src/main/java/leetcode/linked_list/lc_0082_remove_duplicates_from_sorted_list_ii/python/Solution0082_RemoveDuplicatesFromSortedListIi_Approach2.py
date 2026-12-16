# Problem: Remove Duplicates from Sorted List II
# Approach: simple solution
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0082_RemoveDuplicatesFromSortedListIi_Approach2:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head

        dummy = ListNode(-1)  # Dummy node to handle edge cases
        prev = dummy
        prev.next = head
        curr = head

        while curr and curr.next:
            if curr.val == curr.next.val:
                # Skip all duplicates
                while curr.next and curr.val == curr.next.val:
                    curr = curr.next
                prev.next = curr.next  # Skip duplicates
            else:
                prev = prev.next  # Move prev forward if no duplicates
            curr = curr.next  # Move curr forward

        return dummy.next
