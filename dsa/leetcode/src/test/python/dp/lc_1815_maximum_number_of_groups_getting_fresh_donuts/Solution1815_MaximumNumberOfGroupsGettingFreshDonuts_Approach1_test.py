import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1815_maximum_number_of_groups_getting_fresh_donuts/python'))

import pytest

from Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1 import Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1


def test_example1():
    assert Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1().maxHappyGroups(3, [1, 2, 3, 4, 5, 6]) == 4


def test_example2():
    assert Solution1815_MaximumNumberOfGroupsGettingFreshDonuts_Approach1().maxHappyGroups(4, [1, 3, 2, 5, 2, 2, 1, 6]) == 4
