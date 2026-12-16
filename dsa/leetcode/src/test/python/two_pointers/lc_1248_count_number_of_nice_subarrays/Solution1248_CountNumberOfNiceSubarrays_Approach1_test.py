import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1248_count_number_of_nice_subarrays/python'))

import pytest

from Solution1248_CountNumberOfNiceSubarrays_Approach1 import Solution1248_CountNumberOfNiceSubarrays_Approach1


def test_example1():
    assert Solution1248_CountNumberOfNiceSubarrays_Approach1().numberOfSubarrays([1, 1, 2, 1, 1], 3) == 2


def test_example2():
    assert Solution1248_CountNumberOfNiceSubarrays_Approach1().numberOfSubarrays([2, 4, 6], 1) == 0


def test_example3():
    assert Solution1248_CountNumberOfNiceSubarrays_Approach1().numberOfSubarrays([2, 2, 2, 1, 2, 2, 1, 2, 2, 2], 2) == 16
