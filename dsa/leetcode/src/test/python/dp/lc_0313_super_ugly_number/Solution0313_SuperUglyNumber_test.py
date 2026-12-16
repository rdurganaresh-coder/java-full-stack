import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0313_super_ugly_number/python'))

import pytest

from Solution0313_SuperUglyNumber import Solution0313_SuperUglyNumber


def test_example1():
    assert Solution0313_SuperUglyNumber().nthSuperUglyNumber(12, [2, 7, 13, 19]) == 32


def test_example2():
    assert Solution0313_SuperUglyNumber().nthSuperUglyNumber(1, [2, 3, 5]) == 1
