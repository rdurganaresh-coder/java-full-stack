import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3442_maximum_difference_between_even_and_odd_frequency_i/python'))

import pytest

from Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2 import Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2


def test_example1():
    assert Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2().maxDifference('aaaaabbc') == 3


def test_example2():
    assert Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2().maxDifference('abcabcab') == 1
