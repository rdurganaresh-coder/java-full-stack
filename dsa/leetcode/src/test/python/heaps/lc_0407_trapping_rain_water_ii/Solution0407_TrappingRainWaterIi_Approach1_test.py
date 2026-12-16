import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0407_trapping_rain_water_ii/python'))

import pytest

from Solution0407_TrappingRainWaterIi_Approach1 import Solution0407_TrappingRainWaterIi_Approach1


def test_example1():
    assert Solution0407_TrappingRainWaterIi_Approach1().trapRainWater([[1, 4, 3, 1, 3, 2], [3, 2, 1, 3, 2, 4], [2, 3, 3, 2, 3, 1]]) == 4


def test_example2():
    assert Solution0407_TrappingRainWaterIi_Approach1().trapRainWater([[3, 3, 3, 3, 3], [3, 2, 2, 2, 3], [3, 2, 1, 2, 3], [3, 2, 2, 2, 3], [3, 3, 3, 3, 3]]) == 10
