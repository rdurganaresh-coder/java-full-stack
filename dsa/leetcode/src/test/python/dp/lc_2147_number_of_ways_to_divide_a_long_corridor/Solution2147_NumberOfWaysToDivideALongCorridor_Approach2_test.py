import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2147_number_of_ways_to_divide_a_long_corridor/python'))

import pytest

from Solution2147_NumberOfWaysToDivideALongCorridor_Approach2 import Solution2147_NumberOfWaysToDivideALongCorridor_Approach2


def test_example1():
    assert Solution2147_NumberOfWaysToDivideALongCorridor_Approach2().numberOfWays('SSPPSPS') == 3


def test_example2():
    assert Solution2147_NumberOfWaysToDivideALongCorridor_Approach2().numberOfWays('PPSPSP') == 1


def test_example3():
    assert Solution2147_NumberOfWaysToDivideALongCorridor_Approach2().numberOfWays('S') == 0
