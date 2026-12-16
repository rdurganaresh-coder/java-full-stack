import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3028_ant_on_the_boundary/python'))

import pytest

from Solution3028_AntOnTheBoundary import Solution3028_AntOnTheBoundary


def test_example1():
    assert Solution3028_AntOnTheBoundary().returnToBoundaryCount([2, 3, -5]) == 1


def test_example2():
    assert Solution3028_AntOnTheBoundary().returnToBoundaryCount([3, 2, -3, -4]) == 0
