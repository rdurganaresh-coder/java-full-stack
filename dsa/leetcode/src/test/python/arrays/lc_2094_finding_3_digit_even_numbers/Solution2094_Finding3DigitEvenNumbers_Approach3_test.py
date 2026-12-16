import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2094_finding_3_digit_even_numbers/python'))

import pytest

from Solution2094_Finding3DigitEvenNumbers_Approach3 import Solution2094_Finding3DigitEvenNumbers_Approach3


def test_example1():
    assert Solution2094_Finding3DigitEvenNumbers_Approach3().findEvenNumbers([2, 1, 3, 0]) == [102, 120, 130, 132, 210, 230, 302, 310, 312, 320]


def test_example2():
    assert Solution2094_Finding3DigitEvenNumbers_Approach3().findEvenNumbers([2, 2, 8, 8, 2]) == [222, 228, 282, 288, 822, 828, 882]


def test_example3():
    assert Solution2094_Finding3DigitEvenNumbers_Approach3().findEvenNumbers([3, 7, 5]) == []
