import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3197_find_the_minimum_area_to_cover_all_ones_ii/python'))

import pytest

from Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2 import Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2


def test_example1():
    assert Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2().minimumSum([[1, 0, 1], [1, 1, 1]]) == 5


def test_example2():
    assert Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2().minimumSum([[1, 0, 1, 0], [0, 1, 0, 1]]) == 5
