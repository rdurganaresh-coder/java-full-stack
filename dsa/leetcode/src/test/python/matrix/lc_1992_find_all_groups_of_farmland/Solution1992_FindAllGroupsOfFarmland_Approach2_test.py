import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1992_find_all_groups_of_farmland/python'))

import pytest

from Solution1992_FindAllGroupsOfFarmland_Approach2 import Solution1992_FindAllGroupsOfFarmland_Approach2


def test_example1():
    assert sorted(map(repr, Solution1992_FindAllGroupsOfFarmland_Approach2().findFarmland([[1, 0, 0], [0, 1, 1], [0, 1, 1]]))) == sorted(map(repr, [[0, 0, 0, 0], [1, 1, 2, 2]]))


def test_example2():
    assert sorted(map(repr, Solution1992_FindAllGroupsOfFarmland_Approach2().findFarmland([[1, 1], [1, 1]]))) == sorted(map(repr, [[0, 0, 1, 1]]))


def test_example3():
    assert sorted(map(repr, Solution1992_FindAllGroupsOfFarmland_Approach2().findFarmland([[0]]))) == sorted(map(repr, []))
