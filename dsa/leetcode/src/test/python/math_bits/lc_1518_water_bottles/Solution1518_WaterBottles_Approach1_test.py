import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1518_water_bottles/python'))

import pytest

from Solution1518_WaterBottles_Approach1 import Solution1518_WaterBottles_Approach1


def test_example1():
    assert Solution1518_WaterBottles_Approach1().numWaterBottles(9, 3) == 13


def test_example2():
    assert Solution1518_WaterBottles_Approach1().numWaterBottles(15, 4) == 19
