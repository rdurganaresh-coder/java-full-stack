import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3245_alternating_groups_iii/python'))

import pytest

from Solution3245_AlternatingGroupsIii import Solution3245_AlternatingGroupsIii


def test_example1():
    assert Solution3245_AlternatingGroupsIii().numberOfAlternatingGroups([0, 1, 1, 0, 1], [[2, 1, 0], [1, 4]]) == [2]


def test_example2():
    assert Solution3245_AlternatingGroupsIii().numberOfAlternatingGroups([0, 0, 1, 0, 1, 1], [[1, 3], [2, 3, 0], [1, 5]]) == [2, 0]
