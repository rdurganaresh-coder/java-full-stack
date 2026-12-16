import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1552_magnetic_force_between_two_balls/python'))

import pytest

from Solution1552_MagneticForceBetweenTwoBalls import Solution1552_MagneticForceBetweenTwoBalls


def test_example1():
    assert Solution1552_MagneticForceBetweenTwoBalls().maxDistance([1, 2, 3, 4, 7], 3) == 3


def test_example2():
    assert Solution1552_MagneticForceBetweenTwoBalls().maxDistance([5, 4, 3, 2, 1, 1000000000], 2) == 999999999
