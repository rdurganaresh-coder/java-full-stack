import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1326_minimum_number_of_taps_to_open_to_water_a_garden/python'))

import pytest

from Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden import Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden


def test_example1():
    assert Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden().minTaps(5, [3, 4, 1, 1, 0, 0]) == 1


def test_example2():
    assert Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden().minTaps(3, [0, 0, 0, 0]) == -1
