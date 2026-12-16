import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0064_minimum_path_sum/python'))

import pytest

from Solution0064_MinimumPathSum import Solution0064_MinimumPathSum


def test_example1():
    assert Solution0064_MinimumPathSum().minPathSum([[1, 3, 1], [1, 5, 1], [4, 2, 1]]) == 7


def test_example2():
    assert Solution0064_MinimumPathSum().minPathSum([[1, 2, 3], [4, 5, 6]]) == 12
