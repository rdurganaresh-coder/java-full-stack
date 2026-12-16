# Problem: Longest Palindrome After Substring Concatenation II
# Approach: Tries - O (s+t) ^ 2
# Source: https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


#unnecessary tbh
class TrieNode:
    def __init__(self):
        self.map = {}

#n^2 prob okay? (n = s + t)
#basically - try midpoints, extending as far as possible on my "base string", and then extend extra if possible with the extra string
#like if s = abccbd, t = abc, i can have "bccb" from s, and then use the extra "a" on string t to match the extra "a" on string s
#granting "abccb" + "a". Use a trie to figure out how much we can extend (t to the right, s to the left)
#O((t + s)*(t + s)) - t + s midpoints, can extend up to t + s length palindromes
class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3:
    def longestPalindrome(self, s: str, t: str) -> int:
        tTrie = TrieNode()
        #n^2 trie?
        for index in range(len(t)):
            curr = tTrie
            for i in range(index, len(t)):
                char = t[i]
                if char not in curr.map:
                    curr.map[char] = TrieNode()
                curr = curr.map[char]

        sTrie = TrieNode()
        for index in range(len(s) - 1, -1, -1):
            curr = sTrie
            for i in range(index, -1, -1):
                char = s[i]
                if char not in curr.map:
                    curr.map[char] = TrieNode()
                curr = curr.map[char]
        #edge case if the mid points are split between the two strings
        def extendSplit(l, node):
            r = l + 1
            while l >= 0 and s[l] in node.map:
                node = node.map[s[l]]
                l -= 1
                r += 1
            return r - l - 1

        def extend(string, node, extraDir, l, r):

            # print(string, l, r)
            # print(node.map)
            while l >= 0 and r < len(string) and string[l] == string[r]:
                l -= 1
                r += 1
            while (extraDir == 1 and r < len(string) and string[r] in node.map) or \
            (extraDir == -1 and l >= 0 and string[l] in node.map):
                char = ' '
                if extraDir == 1:
                    char = string[r]
                else:
                    char = string[l]
                r += 1
                l -= 1
                node = node.map[char]
            #     print(string, char, l, r)            
            #     print(node.map)
            # print(string, l, r)
            return r - l - 1

        ans = 0
        #try every midpoint
        for mid in range(len(s)):
            ans = max(ans, extend(s, tTrie, -1, mid, mid))
            if mid + 1 < len(s) and s[mid] == s[mid + 1]:
                ans = max(ans, extend(s, tTrie, -1, mid, mid + 1))

            elif s[mid] in tTrie.map:
                ans = max(ans, extendSplit(mid, tTrie))

        for mid in range(len(t)):
            ans = max(ans, extend(t, sTrie, 1, mid, mid))
            if mid + 1 < len(t) and t[mid] == t[mid + 1]:
                ans = max(ans, extend(t, sTrie, 1, mid, mid + 1))

        return ans
