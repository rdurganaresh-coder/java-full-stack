import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2566_maximum_difference_by_remapping_a_digit/python'))

import pytest

from Solution2566_MaximumDifferenceByRemappingADigit_Approach2 import Solution2566_MaximumDifferenceByRemappingADigit_Approach2


def test_example1():
    assert Solution2566_MaximumDifferenceByRemappingADigit_Approach2().minMaxDifference(11891) == 99009


def test_example2():
    assert Solution2566_MaximumDifferenceByRemappingADigit_Approach2().minMaxDifference(90) == 99
