import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3195_find_the_minimum_area_to_cover_all_ones_i/python'))

import pytest

from Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2 import Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2


def test_example1():
    assert Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2().minimumArea([[0, 1, 0], [1, 0, 1]]) == 6


def test_example2():
    assert Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2().minimumArea([[1, 0], [0, 0]]) == 1
