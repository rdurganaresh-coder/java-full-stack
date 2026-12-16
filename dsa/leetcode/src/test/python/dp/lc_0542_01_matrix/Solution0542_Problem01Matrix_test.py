import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0542_01_matrix/python'))

import pytest

from Solution0542_Problem01Matrix import Solution0542_Problem01Matrix


def test_example1():
    assert Solution0542_Problem01Matrix().updateMatrix([[0, 0, 0], [0, 1, 0], [0, 0, 0]]) == [[0, 0, 0], [0, 1, 0], [0, 0, 0]]


def test_example2():
    assert Solution0542_Problem01Matrix().updateMatrix([[0, 0, 0], [0, 1, 0], [1, 1, 1]]) == [[0, 0, 0], [0, 1, 0], [1, 2, 1]]
