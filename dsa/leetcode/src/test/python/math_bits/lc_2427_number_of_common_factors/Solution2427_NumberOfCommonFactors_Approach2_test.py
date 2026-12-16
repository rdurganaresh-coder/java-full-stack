import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2427_number_of_common_factors/python'))

import pytest

from Solution2427_NumberOfCommonFactors_Approach2 import Solution2427_NumberOfCommonFactors_Approach2


def test_example1():
    assert Solution2427_NumberOfCommonFactors_Approach2().commonFactors(12, 6) == 4


def test_example2():
    assert Solution2427_NumberOfCommonFactors_Approach2().commonFactors(25, 30) == 2
