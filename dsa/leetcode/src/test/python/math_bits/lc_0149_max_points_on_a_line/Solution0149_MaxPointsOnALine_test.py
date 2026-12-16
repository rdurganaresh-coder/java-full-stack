import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0149_max_points_on_a_line/python'))

import pytest

from Solution0149_MaxPointsOnALine import Solution0149_MaxPointsOnALine


def test_example1():
    assert Solution0149_MaxPointsOnALine().maxPoints([[1, 1], [2, 2], [3, 3]]) == 3


def test_example2():
    assert Solution0149_MaxPointsOnALine().maxPoints([[1, 1], [3, 2], [5, 3], [4, 1], [2, 3], [1, 4]]) == 4
