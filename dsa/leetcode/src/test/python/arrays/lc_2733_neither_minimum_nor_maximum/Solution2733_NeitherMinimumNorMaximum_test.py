import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2733_neither_minimum_nor_maximum/python'))

import pytest

from Solution2733_NeitherMinimumNorMaximum import Solution2733_NeitherMinimumNorMaximum


def test_example1():
    assert Solution2733_NeitherMinimumNorMaximum().findNonMinOrMax([3, 2, 1, 4]) == 2


def test_example2():
    assert Solution2733_NeitherMinimumNorMaximum().findNonMinOrMax([1, 2]) == -1


def test_example3():
    assert Solution2733_NeitherMinimumNorMaximum().findNonMinOrMax([2, 1, 3]) == 2
