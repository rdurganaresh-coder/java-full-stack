import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2028_find_missing_observations/python'))

import pytest

from Solution2028_FindMissingObservations import Solution2028_FindMissingObservations


def test_example1():
    assert Solution2028_FindMissingObservations().missingRolls([3, 2, 4, 3], 4, 2) == [6, 6]


def test_example2():
    assert Solution2028_FindMissingObservations().missingRolls([1, 5, 6], 3, 4) == [2, 3, 2, 2]


def test_example3():
    assert Solution2028_FindMissingObservations().missingRolls([1, 2, 3, 4], 6, 4) == []
