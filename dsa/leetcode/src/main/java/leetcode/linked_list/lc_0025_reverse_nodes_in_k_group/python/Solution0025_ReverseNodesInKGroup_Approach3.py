# Problem: Reverse Nodes in k-Group
# Approach: Best Solution for Arrays 🚀 in C++, Python and Java || 100% working
# Source: https://leetcode.com/problems/reverse-nodes-in-k-group/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0025_ReverseNodesInKGroup_Approach3:
    def reverse(self, start, end):
        prev, curr = None, start
        while curr != end:
            nxt = curr.next
            curr.next = prev
            prev = curr
            curr = nxt
        return prev

    def reverseKGroup(self, head, k):
        count, temp = 0, head
        while temp and count < k:
            temp = temp.next
            count += 1
        if count < k:
            return head

        new_head = self.reverse(head, temp)
        head.next = self.reverseKGroup(temp, k)
        return new_head
