# Problem: Intersection of Two Linked Lists
# Approach: Clear Initution with clean code 😌
# Source: https://leetcode.com/problems/intersection-of-two-linked-lists/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None

class Solution0160_IntersectionOfTwoLinkedLists_Approach2:
    def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> ListNode:
        a, b = headA, headB

        while a != b:
            a = a.next if a else headB
            b = b.next if b else headA

        return a
