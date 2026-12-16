import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1470_shuffle_the_array/python'))

import pytest

from Solution1470_ShuffleTheArray import Solution1470_ShuffleTheArray


def test_example1():
    assert Solution1470_ShuffleTheArray().shuffle([2, 5, 1, 3, 4, 7], 3) == [2, 3, 5, 4, 1, 7]


def test_example2():
    assert Solution1470_ShuffleTheArray().shuffle([1, 2, 3, 4, 4, 3, 2, 1], 4) == [1, 4, 2, 3, 3, 2, 4, 1]


def test_example3():
    assert Solution1470_ShuffleTheArray().shuffle([1, 1, 2, 2], 2) == [1, 2, 1, 2]
