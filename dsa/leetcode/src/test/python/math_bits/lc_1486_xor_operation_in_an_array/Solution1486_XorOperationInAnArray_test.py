import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1486_xor_operation_in_an_array/python'))

import pytest

from Solution1486_XorOperationInAnArray import Solution1486_XorOperationInAnArray


def test_example1():
    assert Solution1486_XorOperationInAnArray().xorOperation(5, 0) == 8


def test_example2():
    assert Solution1486_XorOperationInAnArray().xorOperation(4, 3) == 8
