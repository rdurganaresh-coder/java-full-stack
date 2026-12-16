import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0042_trapping_rain_water/python'))

import pytest

from Solution0042_TrappingRainWater_Approach3 import Solution0042_TrappingRainWater_Approach3


def test_example1():
    assert Solution0042_TrappingRainWater_Approach3().trap([0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]) == 6


def test_example2():
    assert Solution0042_TrappingRainWater_Approach3().trap([4, 2, 0, 3, 2, 5]) == 9
