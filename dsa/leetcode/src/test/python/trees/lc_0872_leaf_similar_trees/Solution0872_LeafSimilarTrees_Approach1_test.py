import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0872_leaf_similar_trees/python'))

import pytest

from Solution0872_LeafSimilarTrees_Approach1 import Solution0872_LeafSimilarTrees_Approach1


def test_example1():
    assert Solution0872_LeafSimilarTrees_Approach1().leafSimilar([3, 5, 1, 6, 2, 9, 8, None, None, 7, 4], [3, 5, 1, 6, 7, 4, 2, None, None, None, None, None, None, 9, 8]) == True


def test_example2():
    assert Solution0872_LeafSimilarTrees_Approach1().leafSimilar([1, 2, 3], [1, 3, 2]) == False
