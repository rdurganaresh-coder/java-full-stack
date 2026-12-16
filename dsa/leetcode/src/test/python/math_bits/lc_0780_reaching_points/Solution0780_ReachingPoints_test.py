import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0780_reaching_points/python'))

import pytest

from Solution0780_ReachingPoints import Solution0780_ReachingPoints


def test_example1():
    assert Solution0780_ReachingPoints().reachingPoints(1, 1, 3, 5) == True


def test_example2():
    assert Solution0780_ReachingPoints().reachingPoints(1, 1, 2, 2) == False


def test_example3():
    assert Solution0780_ReachingPoints().reachingPoints(1, 1, 1, 1) == True
