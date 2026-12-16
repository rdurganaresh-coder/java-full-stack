import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0816_ambiguous_coordinates/python'))

import pytest

from Solution0816_AmbiguousCoordinates_Approach2 import Solution0816_AmbiguousCoordinates_Approach2


def test_example1():
    assert sorted(map(repr, Solution0816_AmbiguousCoordinates_Approach2().ambiguousCoordinates('(123)'))) == sorted(map(repr, ['(1, 2.3)', '(1, 23)', '(1.2, 3)', '(12, 3)']))


def test_example2():
    assert sorted(map(repr, Solution0816_AmbiguousCoordinates_Approach2().ambiguousCoordinates('(0123)'))) == sorted(map(repr, ['(0, 1.23)', '(0, 12.3)', '(0, 123)', '(0.1, 2.3)', '(0.1, 23)', '(0.12, 3)']))


def test_example3():
    assert sorted(map(repr, Solution0816_AmbiguousCoordinates_Approach2().ambiguousCoordinates('(00011)'))) == sorted(map(repr, ['(0, 0.011)', '(0.001, 1)']))
