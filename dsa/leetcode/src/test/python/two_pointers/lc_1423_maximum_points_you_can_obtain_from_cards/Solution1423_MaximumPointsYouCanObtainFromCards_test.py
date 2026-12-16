import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1423_maximum_points_you_can_obtain_from_cards/python'))

import pytest

from Solution1423_MaximumPointsYouCanObtainFromCards import Solution1423_MaximumPointsYouCanObtainFromCards


def test_example1():
    assert Solution1423_MaximumPointsYouCanObtainFromCards().maxScore([1, 2, 3, 4, 5, 6, 1], 3) == 12


def test_example2():
    assert Solution1423_MaximumPointsYouCanObtainFromCards().maxScore([2, 2, 2], 2) == 4


def test_example3():
    assert Solution1423_MaximumPointsYouCanObtainFromCards().maxScore([9, 7, 7, 9, 7, 7, 9], 7) == 55
