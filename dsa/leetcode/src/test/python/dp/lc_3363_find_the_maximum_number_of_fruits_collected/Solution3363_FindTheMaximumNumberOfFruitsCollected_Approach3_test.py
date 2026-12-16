import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3363_find_the_maximum_number_of_fruits_collected/python'))

import pytest

from Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3 import Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3


def test_example1():
    assert Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3().maxCollectedFruits([[1, 2, 3, 4], [5, 6, 8, 7], [9, 10, 11, 12], [13, 14, 15, 16]]) == 100


def test_example2():
    assert Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach3().maxCollectedFruits([[1, 1], [1, 1]]) == 4
