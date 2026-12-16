# Problem: Maximum Genetic Difference Query
# Approach: 1938. Maximum Genetic Difference Query
# Source: https://leetcode.com/problems/maximum-genetic-difference-query/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class PrefixTree:
    def __init__(self):
        self.children = {}
        self.visit_count = 0

    def modify(self, value, change):
        node = self
        for bit_position in range(17, -1, -1):
            bit = (value >> bit_position) & 1
            if bit not in node.children:
                node.children[bit] = PrefixTree()
            node = node.children[bit]
            node.visit_count += change

    def getOptimalXOR(self, value):
        node, result = self, 0
        for bit_position in range(17, -1, -1):
            bit = (value >> bit_position) & 1
            opposite_bit = 1 - bit
            if opposite_bit in node.children and node.children[opposite_bit].visit_count > 0:
                node = node.children[opposite_bit]
                result |= (1 << bit_position)
            else:
                node = node.children[bit]
        return result


class Solution1938_MaximumGeneticDifferenceQuery_Approach2:
    def maxGeneticDifference(self, parents: List[int], queries: List[List[int]]) -> List[int]:
        num_nodes, num_queries = len(parents), len(queries)
        answers = [-1] * num_queries
        prefix_tree = PrefixTree()
        adjacency_list = [[] for _ in range(num_nodes)]
        query_map = [[] for _ in range(num_nodes)]
        root = -1

        for idx, parent in enumerate(parents):
            if parent == -1:
                root = idx
            else:
                adjacency_list[parent].append(idx)

        for idx, (node, value) in enumerate(queries):
            query_map[node].append((value, idx))

        def depth_first_search(node):
            prefix_tree.modify(node, 1)
            for query_value, query_idx in query_map[node]:
                answers[query_idx] = prefix_tree.getOptimalXOR(query_value)
            for child in adjacency_list[node]:
                depth_first_search(child)
            prefix_tree.modify(node, -1)

        depth_first_search(root)
        return answers
