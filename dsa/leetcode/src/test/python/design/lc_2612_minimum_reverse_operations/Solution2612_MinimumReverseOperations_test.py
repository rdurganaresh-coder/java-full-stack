import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/design/lc_2612_minimum_reverse_operations/python'))

import pytest

from Solution2612_MinimumReverseOperations import Solution2612_MinimumReverseOperations


def test_example1():
    assert Solution2612_MinimumReverseOperations().minReverseOperations(4, 0, [1, 2], 4) == [0, -1, -1, 1]


def test_example2():
    assert Solution2612_MinimumReverseOperations().minReverseOperations(5, 0, [2, 4], 3) == [0, -1, -1, -1, -1]


def test_example3():
    assert Solution2612_MinimumReverseOperations().minReverseOperations(4, 2, [0, 1, 3], 1) == [-1, -1, 0, -1]
