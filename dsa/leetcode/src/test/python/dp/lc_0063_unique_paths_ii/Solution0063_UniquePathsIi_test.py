import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0063_unique_paths_ii/python'))

import pytest

from Solution0063_UniquePathsIi import Solution0063_UniquePathsIi


def test_example1():
    assert Solution0063_UniquePathsIi().uniquePathsWithObstacles([[0, 0, 0], [0, 1, 0], [0, 0, 0]]) == 2


def test_example2():
    assert Solution0063_UniquePathsIi().uniquePathsWithObstacles([[0, 1], [0, 0]]) == 1
