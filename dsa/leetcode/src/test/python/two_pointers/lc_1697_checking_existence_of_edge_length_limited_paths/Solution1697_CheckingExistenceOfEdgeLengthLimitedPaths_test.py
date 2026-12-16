import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1697_checking_existence_of_edge_length_limited_paths/python'))

import pytest

from Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths import Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths


def test_example1():
    assert Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths().distanceLimitedPathsExist(3, [[0, 1, 2], [1, 2, 4], [2, 0, 8], [1, 0, 16]], [[0, 1, 2], [0, 2, 5]]) == [False, True]


def test_example2():
    assert Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths().distanceLimitedPathsExist(5, [[0, 1, 10], [1, 2, 5], [2, 3, 9], [3, 4, 13]], [[0, 4, 14], [1, 4, 13]]) == [True, False]
