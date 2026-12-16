import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1289_minimum_falling_path_sum_ii/python'))

import pytest

from Solution1289_MinimumFallingPathSumIi_Approach3 import Solution1289_MinimumFallingPathSumIi_Approach3


def test_example1():
    assert Solution1289_MinimumFallingPathSumIi_Approach3().minFallingPathSum([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == 13


def test_example2():
    assert Solution1289_MinimumFallingPathSumIi_Approach3().minFallingPathSum([[7]]) == 7
