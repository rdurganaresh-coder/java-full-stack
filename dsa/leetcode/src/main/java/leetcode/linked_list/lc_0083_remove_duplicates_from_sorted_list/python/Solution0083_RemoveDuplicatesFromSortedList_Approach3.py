# Problem: Remove Duplicates from Sorted List
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0083_RemoveDuplicatesFromSortedList_Approach3:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        cur = head
        while cur:
            while cur.next and cur.next.val == cur.val:
                cur.next = cur.next.next
            cur = cur.next
        return head
