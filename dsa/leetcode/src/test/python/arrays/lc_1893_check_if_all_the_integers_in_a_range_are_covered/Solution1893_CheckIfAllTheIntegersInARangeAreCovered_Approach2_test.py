import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1893_check_if_all_the_integers_in_a_range_are_covered/python'))

import pytest

from Solution1893_CheckIfAllTheIntegersInARangeAreCovered_Approach2 import Solution1893_CheckIfAllTheIntegersInARangeAreCovered_Approach2


def test_example1():
    assert Solution1893_CheckIfAllTheIntegersInARangeAreCovered_Approach2().isCovered([[1, 2], [3, 4], [5, 6]], 2, 5) == True


def test_example2():
    assert Solution1893_CheckIfAllTheIntegersInARangeAreCovered_Approach2().isCovered([[1, 10], [10, 20]], 21, 21) == False
