import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1914_cyclically_rotating_a_grid/python'))

import pytest

from Solution1914_CyclicallyRotatingAGrid_Approach2 import Solution1914_CyclicallyRotatingAGrid_Approach2


def test_example1():
    assert Solution1914_CyclicallyRotatingAGrid_Approach2().rotateGrid([[40, 10], [30, 20]], 1) == [[10, 20], [40, 30]]


def test_example2():
    assert Solution1914_CyclicallyRotatingAGrid_Approach2().rotateGrid([[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]], 2) == [[3, 4, 8, 12], [2, 11, 10, 16], [1, 7, 6, 15], [5, 9, 13, 14]]
