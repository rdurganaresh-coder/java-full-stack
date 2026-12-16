import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2088_count_fertile_pyramids_in_a_land/python'))

import pytest

from Solution2088_CountFertilePyramidsInALand_Approach3 import Solution2088_CountFertilePyramidsInALand_Approach3


def test_example1():
    assert Solution2088_CountFertilePyramidsInALand_Approach3().countPyramids([[0, 1, 1, 0], [1, 1, 1, 1]]) == 2


def test_example2():
    assert Solution2088_CountFertilePyramidsInALand_Approach3().countPyramids([[1, 1, 1], [1, 1, 1]]) == 2


def test_example3():
    assert Solution2088_CountFertilePyramidsInALand_Approach3().countPyramids([[1, 1, 1, 1, 0], [1, 1, 1, 1, 1], [1, 1, 1, 1, 1], [0, 1, 0, 0, 1]]) == 13
