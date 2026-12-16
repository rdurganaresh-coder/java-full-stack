import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0807_max_increase_to_keep_city_skyline/python'))

import pytest

from Solution0807_MaxIncreaseToKeepCitySkyline_Approach1 import Solution0807_MaxIncreaseToKeepCitySkyline_Approach1


def test_example1():
    assert Solution0807_MaxIncreaseToKeepCitySkyline_Approach1().maxIncreaseKeepingSkyline([[3, 0, 8, 4], [2, 4, 5, 7], [9, 2, 6, 3], [0, 3, 1, 0]]) == 35


def test_example2():
    assert Solution0807_MaxIncreaseToKeepCitySkyline_Approach1().maxIncreaseKeepingSkyline([[0, 0, 0], [0, 0, 0], [0, 0, 0]]) == 0
