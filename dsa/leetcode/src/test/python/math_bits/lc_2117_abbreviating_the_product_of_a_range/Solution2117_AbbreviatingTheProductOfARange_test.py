import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2117_abbreviating_the_product_of_a_range/python'))

import pytest

from Solution2117_AbbreviatingTheProductOfARange import Solution2117_AbbreviatingTheProductOfARange


def test_example1():
    assert Solution2117_AbbreviatingTheProductOfARange().abbreviateProduct(1, 4) == '24e0'


def test_example2():
    assert Solution2117_AbbreviatingTheProductOfARange().abbreviateProduct(2, 11) == '399168e2'


def test_example3():
    assert Solution2117_AbbreviatingTheProductOfARange().abbreviateProduct(371, 375) == '7219856259e3'
