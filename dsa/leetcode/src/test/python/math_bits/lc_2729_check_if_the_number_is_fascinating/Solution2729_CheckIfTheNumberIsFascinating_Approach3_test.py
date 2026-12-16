import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2729_check_if_the_number_is_fascinating/python'))

import pytest

from Solution2729_CheckIfTheNumberIsFascinating_Approach3 import Solution2729_CheckIfTheNumberIsFascinating_Approach3


def test_example1():
    assert Solution2729_CheckIfTheNumberIsFascinating_Approach3().isFascinating(192) == True


def test_example2():
    assert Solution2729_CheckIfTheNumberIsFascinating_Approach3().isFascinating(100) == False
