import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1463_cherry_pickup_ii/python'))

import pytest

from Solution1463_CherryPickupIi import Solution1463_CherryPickupIi


def test_example1():
    assert Solution1463_CherryPickupIi().cherryPickup([[3, 1, 1], [2, 5, 1], [1, 5, 5], [2, 1, 1]]) == 24


def test_example2():
    assert Solution1463_CherryPickupIi().cherryPickup([[1, 0, 0, 0, 0, 0, 1], [2, 0, 0, 0, 0, 3, 0], [2, 0, 9, 0, 0, 0, 0], [0, 3, 0, 5, 4, 0, 0], [1, 0, 2, 3, 0, 0, 6]]) == 28
