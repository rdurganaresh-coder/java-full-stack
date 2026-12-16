import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0869_reordered_power_of_2/python'))

import pytest

from Solution0869_ReorderedPowerOf2_Approach1 import Solution0869_ReorderedPowerOf2_Approach1


def test_example1():
    assert Solution0869_ReorderedPowerOf2_Approach1().reorderedPowerOf2(1) == True


def test_example2():
    assert Solution0869_ReorderedPowerOf2_Approach1().reorderedPowerOf2(10) == False
