import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1482_minimum_number_of_days_to_make_m_bouquets/python'))

import pytest

from Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2 import Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2


def test_example1():
    assert Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2().minDays([1, 10, 3, 10, 2], 3, 1) == 3


def test_example2():
    assert Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2().minDays([1, 10, 3, 10, 2], 3, 2) == -1


def test_example3():
    assert Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2().minDays([7, 7, 7, 7, 12, 7, 7], 2, 3) == 12
