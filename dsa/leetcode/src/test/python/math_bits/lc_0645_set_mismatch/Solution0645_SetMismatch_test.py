import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0645_set_mismatch/python'))

import pytest

from Solution0645_SetMismatch import Solution0645_SetMismatch


def test_example1():
    assert Solution0645_SetMismatch().findErrorNums([1, 2, 2, 4]) == [2, 3]


def test_example2():
    assert Solution0645_SetMismatch().findErrorNums([1, 1]) == [1, 2]
