import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0941_valid_mountain_array/python'))

import pytest

from Solution0941_ValidMountainArray import Solution0941_ValidMountainArray


def test_example1():
    assert Solution0941_ValidMountainArray().validMountainArray([2, 1]) == False


def test_example2():
    assert Solution0941_ValidMountainArray().validMountainArray([3, 5, 5]) == False


def test_example3():
    assert Solution0941_ValidMountainArray().validMountainArray([0, 3, 2, 1]) == True
