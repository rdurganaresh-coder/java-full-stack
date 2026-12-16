import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1817_finding_the_users_active_minutes/python'))

import pytest

from Solution1817_FindingTheUsersActiveMinutes_Approach1 import Solution1817_FindingTheUsersActiveMinutes_Approach1


def test_example1():
    assert Solution1817_FindingTheUsersActiveMinutes_Approach1().findingUsersActiveMinutes([[0, 5], [1, 2], [0, 2], [0, 5], [1, 3]], 5) == [0, 2, 0, 0, 0]


def test_example2():
    assert Solution1817_FindingTheUsersActiveMinutes_Approach1().findingUsersActiveMinutes([[1, 1], [2, 2], [2, 3]], 4) == [1, 1, 0, 0]
