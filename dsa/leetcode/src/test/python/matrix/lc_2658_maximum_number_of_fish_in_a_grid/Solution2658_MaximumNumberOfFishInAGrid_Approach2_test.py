import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2658_maximum_number_of_fish_in_a_grid/python'))

import pytest

from Solution2658_MaximumNumberOfFishInAGrid_Approach2 import Solution2658_MaximumNumberOfFishInAGrid_Approach2


def test_example1():
    assert Solution2658_MaximumNumberOfFishInAGrid_Approach2().findMaxFish([[0, 2, 1, 0], [4, 0, 0, 3], [1, 0, 0, 4], [0, 3, 2, 0]]) == 7


def test_example2():
    assert Solution2658_MaximumNumberOfFishInAGrid_Approach2().findMaxFish([[1, 0, 0, 0], [0, 0, 0, 0], [0, 0, 0, 0], [0, 0, 0, 1]]) == 1
