import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2594_minimum_time_to_repair_cars/python'))

import pytest

from Solution2594_MinimumTimeToRepairCars_Approach1 import Solution2594_MinimumTimeToRepairCars_Approach1


def test_example1():
    assert Solution2594_MinimumTimeToRepairCars_Approach1().repairCars([4, 2, 3, 1], 10) == 16


def test_example2():
    assert Solution2594_MinimumTimeToRepairCars_Approach1().repairCars([5, 1, 8], 6) == 16
