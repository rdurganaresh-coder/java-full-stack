import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2306_naming_a_company/python'))

import pytest

from Solution2306_NamingACompany import Solution2306_NamingACompany


def test_example1():
    assert Solution2306_NamingACompany().distinctNames(['coffee', 'donuts', 'time', 'toffee']) == 6


def test_example2():
    assert Solution2306_NamingACompany().distinctNames(['lack', 'back']) == 0
