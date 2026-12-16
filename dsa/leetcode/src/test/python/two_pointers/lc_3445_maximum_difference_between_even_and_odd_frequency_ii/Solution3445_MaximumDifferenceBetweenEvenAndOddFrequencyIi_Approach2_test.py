import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3445_maximum_difference_between_even_and_odd_frequency_ii/python'))

import pytest

from Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2 import Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2


def test_example1():
    assert Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2().maxDifference('12233', 4) == -1


def test_example2():
    assert Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2().maxDifference('1122211', 3) == 1


def test_example3():
    assert Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2().maxDifference('110', 3) == -1
