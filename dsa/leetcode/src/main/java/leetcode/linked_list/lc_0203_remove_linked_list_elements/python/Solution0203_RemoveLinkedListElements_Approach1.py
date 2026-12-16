# Problem: Remove Linked List Elements
# Approach: 【Video】Dummy Pointer
# Source: https://leetcode.com/problems/remove-linked-list-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0203_RemoveLinkedListElements_Approach1:
    def removeElements(self, head: Optional[ListNode], val: int) -> Optional[ListNode]:
        ans = ListNode(0, head)
        dummy = ans

        while dummy:
            while dummy.next and dummy.next.val == val:
                dummy.next = dummy.next.next
            dummy = dummy.next

        return ans.next
