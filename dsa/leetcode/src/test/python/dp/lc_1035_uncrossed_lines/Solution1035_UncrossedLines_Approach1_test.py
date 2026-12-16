import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1035_uncrossed_lines/python'))

import pytest

from Solution1035_UncrossedLines_Approach1 import Solution1035_UncrossedLines_Approach1


def test_example1():
    assert Solution1035_UncrossedLines_Approach1().maxUncrossedLines([1, 4, 2], [1, 2, 4]) == 2


def test_example2():
    assert Solution1035_UncrossedLines_Approach1().maxUncrossedLines([2, 5, 1, 2, 5], [10, 5, 2, 1, 5, 2]) == 3


def test_example3():
    assert Solution1035_UncrossedLines_Approach1().maxUncrossedLines([1, 3, 7, 1, 7, 5], [1, 9, 2, 5, 1]) == 2
