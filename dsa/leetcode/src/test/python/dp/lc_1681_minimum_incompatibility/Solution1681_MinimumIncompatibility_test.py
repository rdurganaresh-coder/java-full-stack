import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1681_minimum_incompatibility/python'))

import pytest

from Solution1681_MinimumIncompatibility import Solution1681_MinimumIncompatibility


def test_example1():
    assert Solution1681_MinimumIncompatibility().minimumIncompatibility([1, 2, 1, 4], 2) == 4


def test_example2():
    assert Solution1681_MinimumIncompatibility().minimumIncompatibility([6, 3, 8, 1, 3, 1, 2, 2], 4) == 6


def test_example3():
    assert Solution1681_MinimumIncompatibility().minimumIncompatibility([5, 3, 3, 6, 3, 3], 3) == -1
