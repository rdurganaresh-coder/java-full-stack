import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1123_lowest_common_ancestor_of_deepest_leaves/python'))

import pytest

from Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2 import Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2


def test_example1():
    assert Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2().lcaDeepestLeaves([3, 5, 1, 6, 2, 0, 8, None, None, 7, 4]) == [2, 7, 4]


def test_example2():
    assert Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2().lcaDeepestLeaves([1]) == [1]


def test_example3():
    assert Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2().lcaDeepestLeaves([0, 1, 3, None, 2]) == [2]
