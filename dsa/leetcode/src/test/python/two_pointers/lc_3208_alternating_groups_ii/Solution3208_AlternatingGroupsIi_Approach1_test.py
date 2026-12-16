import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3208_alternating_groups_ii/python'))

import pytest

from Solution3208_AlternatingGroupsIi_Approach1 import Solution3208_AlternatingGroupsIi_Approach1


def test_example1():
    assert Solution3208_AlternatingGroupsIi_Approach1().numberOfAlternatingGroups([0, 1, 0, 1, 0], 3) == 3


def test_example2():
    assert Solution3208_AlternatingGroupsIi_Approach1().numberOfAlternatingGroups([0, 1, 0, 0, 1, 0, 1], 6) == 2


def test_example3():
    assert Solution3208_AlternatingGroupsIi_Approach1().numberOfAlternatingGroups([1, 1, 0, 1], 4) == 0
