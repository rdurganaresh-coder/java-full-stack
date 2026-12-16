import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2119_a_number_after_a_double_reversal/python'))

import pytest

from Solution2119_ANumberAfterADoubleReversal_Approach2 import Solution2119_ANumberAfterADoubleReversal_Approach2


def test_example1():
    assert Solution2119_ANumberAfterADoubleReversal_Approach2().isSameAfterReversals(526) == True


def test_example2():
    assert Solution2119_ANumberAfterADoubleReversal_Approach2().isSameAfterReversals(1800) == False


def test_example3():
    assert Solution2119_ANumberAfterADoubleReversal_Approach2().isSameAfterReversals(0) == True
