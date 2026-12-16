import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3099_harshad_number/python'))

import pytest

from Solution3099_HarshadNumber import Solution3099_HarshadNumber


def test_example1():
    assert Solution3099_HarshadNumber().sumOfTheDigitsOfHarshadNumber(18) == 9


def test_example2():
    assert Solution3099_HarshadNumber().sumOfTheDigitsOfHarshadNumber(23) == -1
