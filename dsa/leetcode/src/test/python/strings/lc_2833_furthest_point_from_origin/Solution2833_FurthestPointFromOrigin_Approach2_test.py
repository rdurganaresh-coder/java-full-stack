import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2833_furthest_point_from_origin/python'))

import pytest

from Solution2833_FurthestPointFromOrigin_Approach2 import Solution2833_FurthestPointFromOrigin_Approach2


def test_example1():
    assert Solution2833_FurthestPointFromOrigin_Approach2().furthestDistanceFromOrigin('L_RL__R') == 3


def test_example2():
    assert Solution2833_FurthestPointFromOrigin_Approach2().furthestDistanceFromOrigin('_R__LL_') == 5


def test_example3():
    assert Solution2833_FurthestPointFromOrigin_Approach2().furthestDistanceFromOrigin('_______') == 7
