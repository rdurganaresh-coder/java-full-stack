import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2939_maximum_xor_product/python'))

import pytest

from Solution2939_MaximumXorProduct import Solution2939_MaximumXorProduct


def test_example1():
    assert Solution2939_MaximumXorProduct().maximumXorProduct(12, 5, 4) == 98


def test_example2():
    assert Solution2939_MaximumXorProduct().maximumXorProduct(6, 7, 5) == 930


def test_example3():
    assert Solution2939_MaximumXorProduct().maximumXorProduct(1, 6, 3) == 12
