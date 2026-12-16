import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1036_escape_a_large_maze/python'))

import pytest

from Solution1036_EscapeALargeMaze import Solution1036_EscapeALargeMaze


def test_example1():
    assert Solution1036_EscapeALargeMaze().isEscapePossible([[0, 1], [1, 0]], [0, 0], [0, 2]) == False


def test_example2():
    assert Solution1036_EscapeALargeMaze().isEscapePossible([], [0, 0], [999999, 999999]) == True
