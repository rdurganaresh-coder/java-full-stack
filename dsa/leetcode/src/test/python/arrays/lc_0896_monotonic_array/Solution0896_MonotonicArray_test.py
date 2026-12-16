import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0896_monotonic_array/python'))

import pytest

from Solution0896_MonotonicArray import Solution0896_MonotonicArray


def test_example1():
    assert Solution0896_MonotonicArray().isMonotonic([1, 2, 2, 3]) == True


def test_example2():
    assert Solution0896_MonotonicArray().isMonotonic([6, 5, 4, 4]) == True


def test_example3():
    assert Solution0896_MonotonicArray().isMonotonic([1, 3, 2]) == False
