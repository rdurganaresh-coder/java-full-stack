import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3316_find_maximum_removals_from_source_string/python'))

import pytest

from Solution3316_FindMaximumRemovalsFromSourceString import Solution3316_FindMaximumRemovalsFromSourceString


def test_example1():
    assert Solution3316_FindMaximumRemovalsFromSourceString().maxRemovals('abbaa', 'aba', [0, 1, 2]) == 1


def test_example2():
    assert Solution3316_FindMaximumRemovalsFromSourceString().maxRemovals('bcda', 'd', [0, 3]) == 2


def test_example3():
    assert Solution3316_FindMaximumRemovalsFromSourceString().maxRemovals('dda', 'dda', [0, 1, 2]) == 0


def test_example4():
    assert Solution3316_FindMaximumRemovalsFromSourceString().maxRemovals('yeyeykyded', 'yeyyd', [0, 2, 3, 4]) == 2
