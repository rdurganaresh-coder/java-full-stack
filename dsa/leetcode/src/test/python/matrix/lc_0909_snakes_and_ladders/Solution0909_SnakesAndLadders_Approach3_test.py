import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0909_snakes_and_ladders/python'))

import pytest

from Solution0909_SnakesAndLadders_Approach3 import Solution0909_SnakesAndLadders_Approach3


def test_example1():
    assert Solution0909_SnakesAndLadders_Approach3().snakesAndLadders([[-1, -1, -1, -1, -1, -1], [-1, -1, -1, -1, -1, -1], [-1, -1, -1, -1, -1, -1], [-1, 35, -1, -1, 13, -1], [-1, -1, -1, -1, -1, -1], [-1, 15, -1, -1, -1, -1]]) == 4


def test_example2():
    assert Solution0909_SnakesAndLadders_Approach3().snakesAndLadders([[-1, -1], [-1, 3]]) == 1
