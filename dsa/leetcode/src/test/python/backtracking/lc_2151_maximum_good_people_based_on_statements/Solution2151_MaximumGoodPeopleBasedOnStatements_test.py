import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2151_maximum_good_people_based_on_statements/python'))

import pytest

from Solution2151_MaximumGoodPeopleBasedOnStatements import Solution2151_MaximumGoodPeopleBasedOnStatements


def test_example1():
    assert Solution2151_MaximumGoodPeopleBasedOnStatements().maximumGood([[2, 1, 2], [1, 2, 2], [2, 0, 2]]) == 2


def test_example2():
    assert Solution2151_MaximumGoodPeopleBasedOnStatements().maximumGood([[2, 0], [0, 2]]) == 1
