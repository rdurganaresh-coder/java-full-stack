import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0050_pow_x_n/python'))

import pytest

from Solution0050_PowXN_Approach1 import Solution0050_PowXN_Approach1


def test_example1():
    assert Solution0050_PowXN_Approach1().myPow(2.0, 10) == pytest.approx(1024.0, abs=1e-5)


def test_example2():
    assert Solution0050_PowXN_Approach1().myPow(2.1, 3) == pytest.approx(9.261, abs=1e-5)


def test_example3():
    assert Solution0050_PowXN_Approach1().myPow(2.0, -2) == pytest.approx(0.25, abs=1e-5)
