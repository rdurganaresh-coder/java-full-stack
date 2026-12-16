import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0413_arithmetic_slices/python'))

import pytest

from Solution0413_ArithmeticSlices import Solution0413_ArithmeticSlices


def test_example1():
    assert Solution0413_ArithmeticSlices().numberOfArithmeticSlices([1, 2, 3, 4]) == 3


def test_example2():
    assert Solution0413_ArithmeticSlices().numberOfArithmeticSlices([1]) == 0
