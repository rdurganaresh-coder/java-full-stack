import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2358_maximum_number_of_groups_entering_a_competition/python'))

import pytest

from Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2 import Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2


def test_example1():
    assert Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2().maximumGroups([10, 6, 12, 7, 3, 5]) == 3


def test_example2():
    assert Solution2358_MaximumNumberOfGroupsEnteringACompetition_Approach2().maximumGroups([8, 8]) == 1
