# Problem: Next Greater Node In Linked List
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/next-greater-node-in-linked-list/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution1019_NextGreaterNodeInLinkedList_Approach1:
    def nextLargerNodes(self, head: ListNode) -> List[int]:
        values = []
        while head:
            values.append(head.val)
            head = head.next

        answer = [0] * len(values)
        stack = []

        for i, value in enumerate(values):
            while stack and values[stack[-1]] < value:
                smaller = stack.pop()
                answer[smaller] = value
            stack.append(i)

        return answer
