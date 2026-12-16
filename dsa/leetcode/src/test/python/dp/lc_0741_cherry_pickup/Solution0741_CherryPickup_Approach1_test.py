import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0741_cherry_pickup/python'))

import pytest

from Solution0741_CherryPickup_Approach1 import Solution0741_CherryPickup_Approach1


def test_example1():
    assert Solution0741_CherryPickup_Approach1().cherryPickup([[0, 1, -1], [1, 0, -1], [1, 1, 1]]) == 5


def test_example2():
    assert Solution0741_CherryPickup_Approach1().cherryPickup([[1, 1, -1], [1, -1, 1], [-1, 1, 1]]) == 0
