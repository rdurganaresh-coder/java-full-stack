import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1052_grumpy_bookstore_owner/python'))

import pytest

from Solution1052_GrumpyBookstoreOwner import Solution1052_GrumpyBookstoreOwner


def test_example1():
    assert Solution1052_GrumpyBookstoreOwner().maxSatisfied([1, 0, 1, 2, 1, 1, 7, 5], [0, 1, 0, 1, 0, 1, 0, 1], 3) == 16


def test_example2():
    assert Solution1052_GrumpyBookstoreOwner().maxSatisfied([1], [0], 1) == 1
