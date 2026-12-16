# Problem: Intersection of Two Linked Lists
# Approach: 【Video】This is based on the same principle as 3 + 2 = 5 and 2 + 3 = 5.
# Source: https://leetcode.com/problems/intersection-of-two-linked-lists/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0160_IntersectionOfTwoLinkedLists_Approach1:
    def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> Optional[ListNode]:
        lista = headA
        listb = headB

        while lista != listb:
            lista = lista.next if lista else headB
            listb = listb.next if listb else headA

        return listb
