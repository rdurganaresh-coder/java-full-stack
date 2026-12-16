# Problem: Minimum Cost to Change the Final Value of Expression
# Approach: Expression Tree + dfs
# Source: https://leetcode.com/problems/minimum-cost-to-change-the-final-value-of-expression/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Node(object):
    def __init__(self, val=" ", left=None, right=None):
         self.val = val
         self.left = left
         self.right = right


class Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach3:
    def expTree(self, s: str) -> 'Node':
        stack = []
        postfix = ''
        for a in s:
            if a.isdigit():
                postfix+=a
            elif a in '|&':
                while stack and stack[-1]!='(':
                    postfix+=stack.pop()
                stack.append(a)
            elif a == '(':
                stack.append(a)
            else:
                while stack and stack[-1]!='(':
                    postfix+=stack.pop()
                stack.pop()
        while stack:
            postfix+=stack.pop()
        def helper(p):
            n = len(p)
            stack = []
            for i in range(n):
                if p[i] in '|&':
                    r = stack.pop()
                    l = stack.pop()
                    currnode = Node(p[i])
                    currnode.left = l
                    currnode.right = r
                    stack.append(currnode)
                else:
                    stack.append(Node(p[i]))
            return stack[0]

        return helper(postfix)
    def minOperationsToFlip(self, expression):
        root = self.expTree(expression)
        def dfs(node):
            if node.val in '01':
                return int(node.val),1
            else:
                v1,c1 = dfs(node.left)
                v2,c2 = dfs(node.right)
                op = node.val
                if op == '&': 
                    v = v1&v2
                    if (v1,v2) == (1,1):
                        return v,min(c1,c2)
                    elif (v1,v2) == (1,0):
                        return v,1
                    elif (v1,v2) == (0,1):
                        return v,1
                    else:
                        return v,min(c1,c2)+1
                if op == '|': 
                    v = v1|v2
                    if (v1,v2) == (1,1):
                        return v,min(c1,c2)+1
                    elif (v1,v2) == (1,0):
                        return v,1
                    elif (v1,v2) == (0,1):
                        return v,1
                    else:
                        return v,min(c1,c2)


        return dfs(root)[1]
