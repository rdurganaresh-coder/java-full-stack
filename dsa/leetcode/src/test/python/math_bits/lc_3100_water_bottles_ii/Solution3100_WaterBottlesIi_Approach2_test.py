import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3100_water_bottles_ii/python'))

import pytest

from Solution3100_WaterBottlesIi_Approach2 import Solution3100_WaterBottlesIi_Approach2


def test_example1():
    assert Solution3100_WaterBottlesIi_Approach2().maxBottlesDrunk(13, 6) == 15


def test_example2():
    assert Solution3100_WaterBottlesIi_Approach2().maxBottlesDrunk(10, 3) == 13
