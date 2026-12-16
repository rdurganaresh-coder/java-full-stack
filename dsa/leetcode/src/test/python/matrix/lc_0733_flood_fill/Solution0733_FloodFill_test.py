import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0733_flood_fill/python'))

import pytest

from Solution0733_FloodFill import Solution0733_FloodFill


def test_example1():
    assert Solution0733_FloodFill().floodFill([[1, 1, 1], [1, 1, 0], [1, 0, 1]], 1, 1, 2) == [[2, 2, 2], [2, 2, 0], [2, 0, 1]]


def test_example2():
    assert Solution0733_FloodFill().floodFill([[0, 0, 0], [0, 0, 0]], 0, 0, 0) == [[0, 0, 0], [0, 0, 0]]
