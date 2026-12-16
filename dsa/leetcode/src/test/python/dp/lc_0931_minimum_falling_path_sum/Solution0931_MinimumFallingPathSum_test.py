import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0931_minimum_falling_path_sum/python'))

import pytest

from Solution0931_MinimumFallingPathSum import Solution0931_MinimumFallingPathSum


def test_example1():
    assert Solution0931_MinimumFallingPathSum().minFallingPathSum([[2, 1, 3], [6, 5, 4], [7, 8, 9]]) == 13


def test_example2():
    assert Solution0931_MinimumFallingPathSum().minFallingPathSum([[-19, 57], [-40, -5]]) == -59
