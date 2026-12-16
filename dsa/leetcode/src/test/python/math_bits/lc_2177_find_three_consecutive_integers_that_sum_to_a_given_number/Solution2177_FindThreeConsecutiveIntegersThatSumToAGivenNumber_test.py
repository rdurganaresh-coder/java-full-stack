import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2177_find_three_consecutive_integers_that_sum_to_a_given_number/python'))

import pytest

from Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber import Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber


def test_example1():
    assert Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber().sumOfThree(33) == [10, 11, 12]


def test_example2():
    assert Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber().sumOfThree(4) == []
