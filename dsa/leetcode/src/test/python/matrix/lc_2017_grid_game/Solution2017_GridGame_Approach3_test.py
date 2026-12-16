import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2017_grid_game/python'))

import pytest

from Solution2017_GridGame_Approach3 import Solution2017_GridGame_Approach3


def test_example1():
    assert Solution2017_GridGame_Approach3().gridGame([[2, 5, 4], [1, 5, 1]]) == 4


def test_example2():
    assert Solution2017_GridGame_Approach3().gridGame([[3, 3, 1], [8, 5, 2]]) == 4


def test_example3():
    assert Solution2017_GridGame_Approach3().gridGame([[1, 3, 1, 15], [1, 3, 3, 1]]) == 7
