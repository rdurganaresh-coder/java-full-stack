# Problem: Find the Longest Balanced Substring of a Binary String
# Approach: Python 3   ||   5 lines, iteration,  w/example   ||   T/S: 99% / 99%
# Source: https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach1:
    def findTheLongestBalancedSubstring(self, s: str) -> int:

        string = ''                             #  Example: "01000111101"

        for i in range(25):                     #   i    string              s     
                                                #  –––   ––––––        ––––––––––––––
            string = '0'+ string + '1'          #   0    ""           "01000111101"
            if string not in s: return 2*i      #   1    "01"         "|01|00|01|111|01|"
                                                #   2    "0011"       "010|0011|1101"
        return 50                               #   3    "000111"     "01|000111|101" 

                                                #      return 2*3 = 6
