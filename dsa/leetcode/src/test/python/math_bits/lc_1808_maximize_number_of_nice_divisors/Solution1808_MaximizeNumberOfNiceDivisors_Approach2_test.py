import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1808_maximize_number_of_nice_divisors/python'))

import pytest

from Solution1808_MaximizeNumberOfNiceDivisors_Approach2 import Solution1808_MaximizeNumberOfNiceDivisors_Approach2


def test_example1():
    assert Solution1808_MaximizeNumberOfNiceDivisors_Approach2().maxNiceDivisors(5) == 6


def test_example2():
    assert Solution1808_MaximizeNumberOfNiceDivisors_Approach2().maxNiceDivisors(8) == 18
