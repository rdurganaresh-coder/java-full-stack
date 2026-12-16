import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1906_minimum_absolute_difference_queries/python'))

import pytest

from Solution1906_MinimumAbsoluteDifferenceQueries_Approach3 import Solution1906_MinimumAbsoluteDifferenceQueries_Approach3


def test_example1():
    assert Solution1906_MinimumAbsoluteDifferenceQueries_Approach3().minDifference([1, 3, 4, 8], [[0, 1], [1, 2], [2, 3], [0, 3]]) == [2, 1, 4, 1]


def test_example2():
    assert Solution1906_MinimumAbsoluteDifferenceQueries_Approach3().minDifference([4, 5, 2, 2, 7, 10], [[2, 3], [0, 2], [0, 5], [3, 5]]) == [-1, 1, 1, 3]
