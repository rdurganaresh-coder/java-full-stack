import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3447_assign_elements_to_groups_with_constraints/python'))

import pytest

from Solution3447_AssignElementsToGroupsWithConstraints_Approach3 import Solution3447_AssignElementsToGroupsWithConstraints_Approach3


def test_example1():
    assert Solution3447_AssignElementsToGroupsWithConstraints_Approach3().assignElements([8, 4, 3, 2, 4], [4, 2]) == [0, 0, -1, 1, 0]


def test_example2():
    assert Solution3447_AssignElementsToGroupsWithConstraints_Approach3().assignElements([2, 3, 5, 7], [5, 3, 3]) == [-1, 1, 0, -1]


def test_example3():
    assert Solution3447_AssignElementsToGroupsWithConstraints_Approach3().assignElements([10, 21, 30, 41], [2, 1]) == [0, 1, 0, 1]
