# Problem: Frequencies of Shortest Supersequences
# Approach: No Edge Cases - Just Cycle Detection - Python3
# Source: https://leetcode.com/problems/frequencies-of-shortest-supersequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3435_FrequenciesOfShortestSupersequences_Approach2:
    def supersequences(self, words: List[str]) -> List[List[int]]:
        # Each cycle needs at least one duplicate letter
        # Iterate over 2^16 possible choices to NOT double
        # Check if any of the choices are part of a cycle together
        # If they are, this is invalid
        adjList = {}
        for word in words:
            adjList[word[0]] = adjList.get(word[0], [])
            adjList[word[1]] = adjList.get(word[1], [])
            adjList[word[0]].append(word[1])
        letters = list(adjList.keys())

        def findCycle(node, valids, visited, recurSet):
            recurSet.add(node)
            visited.add(node)

            for neighbor in adjList[node]:
                if neighbor in recurSet: return True
                if neighbor in visited or neighbor not in valids: continue
                if findCycle(neighbor, valids, visited, recurSet): return True

            recurSet.remove(node)

        N = len(letters)
        minLength = N << 1
        validSet = set()
        for i in range(1 << N):
            noDouble = []
            length = 0
            for shift in range(N):
                length += 2
                if not i & (1 << shift):
                    noDouble.append(letters[shift])
                    length -= 1

            visited = set()
            valid = True
            for node in noDouble:
                if node in visited: continue
                if findCycle(node, noDouble, visited, set()):
                    valid = False
                    break

            if valid:
                minLength = min(minLength, length)
                if minLength == length: validSet.add(tuple(noDouble))

        ans = []
        for i in range(1 << N):
            noDouble = []
            length = 0
            for shift in range(N):
                length += 2
                if not i & (1 << shift):
                    noDouble.append(letters[shift])
                    length -= 1

            if length == minLength and tuple(noDouble) in validSet:
                curr = [0] * 26
                for char in letters:
                    curr[ord(char) - ord('a')] = 2
                    if char in noDouble:
                        curr[ord(char) - ord('a')] -= 1
                ans.append(curr)

        return ans
