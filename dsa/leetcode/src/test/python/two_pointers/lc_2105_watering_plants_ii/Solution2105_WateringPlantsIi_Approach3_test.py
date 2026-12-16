import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2105_watering_plants_ii/python'))

import pytest

from Solution2105_WateringPlantsIi_Approach3 import Solution2105_WateringPlantsIi_Approach3


def test_example1():
    assert Solution2105_WateringPlantsIi_Approach3().minimumRefill([2, 2, 3, 3], 5, 5) == 1


def test_example2():
    assert Solution2105_WateringPlantsIi_Approach3().minimumRefill([2, 2, 3, 3], 3, 4) == 2


def test_example3():
    assert Solution2105_WateringPlantsIi_Approach3().minimumRefill([5], 10, 8) == 0
