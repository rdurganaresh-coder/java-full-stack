# Problem: Merge BSTs to Create Single BST
# Approach: python soln: DFS/BFS to validate roots/graph -> construct and validate BST
# Source: https://leetcode.com/problems/merge-bsts-to-create-single-bst/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1932_MergeBstsToCreateSingleBst_Approach3:
    def canMerge(self, trees: List[TreeNode]) -> Optional[TreeNode]:
        n = len(trees)
        # 1: Build root_map (root_value → tree_index)
        root_map = {tree.val: i for i, tree in enumerate(trees)}

        # 2: Build leaf_map with parent context
        leaf_map = defaultdict(list)  # val -> [(tree_idx, low_b, high_b, leaf_node, parent_node, is_left), ...]
        for i, tree in enumerate(trees):
            # (node, low_b, high_b, parent_node, is_left_child_flag)
            stack = [(tree, float('-inf'), float('inf'), None, None)]
            while stack:
                node, low_b, high_b, parent, is_left = stack.pop()
                if not node.left and not node.right:  # leaf
                    leaf_map[node.val].append((i, low_b, high_b, node, parent, is_left))
                else:
                    if node.right:
                        stack.append((node.right, node.val, high_b, node, False))
                    if node.left:
                        stack.append((node.left, low_b, node.val, node, True))

        # 3: Build parent array (tree indices only)
        parent = [-1] * n  # -1 = no parent
        for i in range(n):
            r = trees[i].val
            candidates = [entry for entry in leaf_map[r] if entry[0] != i]  # Exclude self
            if len(candidates) == 1:
                parent[i] = candidates[0][0]
            elif len(candidates) > 1:
                return None  # Ambiguous attachment (multiple valid leaves)
            else:
                parent[i] = -1 # candidate root

        # 4: Validate root conditions
        roots = [i for i in range(n) if parent[i] == -1]
        if len(roots) != 1: 
            return None
        candidate = roots[0]

        if n > 1:
            # Check if candidate's value appears as leaf in ANY OTHER tree
            for entry in leaf_map.get(trees[candidate].val, []):
                if entry[0] != candidate:  # entry[0] is tree_idx
                    return None  # Found in another tree → invalid root

        # 5: graph validation: BFS over tree indices to check cycles 
        children = [[] for _ in range(n)]
        for i in range(n):
            if parent[i] != -1:
                children[parent[i]].append(i)

        visited = [False] * n
        q = deque([candidate])
        visited[candidate] = True
        count = 1
        while q:
            u = q.popleft()
            for v in children[u]:
                if visited[v]: 
                    return None  # cycle
                visited[v] = True
                count += 1
                q.append(v)
        if count != n: 
            return None  # disconnected

        # 5. construct merged BST
        # Compute processing order: deepest trees first (bottom-up in attachment graph)
        depth = [-1] * n
        depth[candidate] = 0
        q = deque([candidate])
        while q:
            u = q.popleft()
            for v in children[u]:  # children from validated attachment graph
                depth[v] = depth[u] + 1
                q.append(v)
        order = sorted(range(n), key=lambda i: depth[i], reverse=True)  # deepest first

        # Attach in bottom-up order
        for tree_idx in order:  # deepest trees first
            for child_idx in children[tree_idx]:
                attach_val = trees[child_idx].val
                # Find exact leaf entry in parent tree (tree_idx) for this attachment
                candidates = [e for e in leaf_map[attach_val] if e[0] == tree_idx]
                _, _, _, _, parent_node, is_left = candidates[0]

                # Replace parent's child pointer with CHILD TREE'S ROOT NODE
                if is_left:
                    parent_node.left = trees[child_idx]  # Attach entire child tree HERE
                else:
                    parent_node.right = trees[child_idx]

        # 6. Validate BST properties
        def is_valid_bst(node, low=float('-inf'), high=float('inf')):
            if not node:
                return True
            if not (low < node.val < high):
                return False
            return (is_valid_bst(node.left, low, node.val) and 
                    is_valid_bst(node.right, node.val, high))

        if not is_valid_bst(trees[candidate]):
            return None

        # Return fully merged root if all validation passed
        return trees[candidate]
