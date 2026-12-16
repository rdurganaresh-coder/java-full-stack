import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0343_integer_break/python'))

import pytest

from Solution0343_IntegerBreak import Solution0343_IntegerBreak


def test_example1():
    assert Solution0343_IntegerBreak().integerBreak(2) == 1


def test_example2():
    assert Solution0343_IntegerBreak().integerBreak(10) == 36
