# Problem: Remove Duplicates from Sorted List
# Approach: 100% Beats >> Beginner friendly >> Single loop used >> Easy code
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0083_RemoveDuplicatesFromSortedList_Approach2:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        curr=head
        while curr and curr.next:
            if curr.val==curr.next.val:
                curr.next=curr.next.next
            else:
                curr=curr.next
        return head
