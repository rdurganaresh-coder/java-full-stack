# Problem: Decode String
# Approach: 🛑 STOP using Recursion! | 🎬 Animated 2-Stack Explanation | Easy to Understand | C++/ Java/ Py/ JS
# Source: https://leetcode.com/problems/decode-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0394_DecodeString_Approach2:
    def decodeString(self, s: str) -> str:
        if not s: return s

        currNum = 0
        intStack = []
        strStack = []

        for x in s:
            if x.isdigit():
                currNum = (currNum * 10) + int(x)
            else:
                if x == '[':
                    intStack.append(currNum)
                    currNum = 0
                    strStack.append(x)
                elif x == ']':
                    temp = ""
                    while strStack and strStack[-1] != "[":
                        temp = strStack.pop() + temp
                    strStack.pop() # Remove "["

                    num = intStack.pop()
                    # Multiply and push back
                    strStack.append(temp * num)
                else:
                    strStack.append(x)

        ans = ""
        while strStack:
            ans = strStack.pop() + ans

        return ans
