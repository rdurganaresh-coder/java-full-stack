# Problem: Partition List
# Approach: Python3    ||   14 lines, w/ explanation     ||     T/S: 93% / 99%
# Source: https://leetcode.com/problems/partition-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0086_PartitionList_Approach3:    
    def partition(self, head: ListNode, k: int) -> ListNode:

        if not head: return None           
        less, more = ListNode(), ListNode()         # <-- 1
        lNode, mNode = less, more

        while head :                                # <-- 2                 
            if head.val < k :
                lNode.next = head
                lNode = lNode.next
            else:
                mNode.next = head
                mNode = mNode.next
            head=head.next

        lNode.next, mNode.next = more.next, None    # <-- 3

        return less.next                            # <-- 4
