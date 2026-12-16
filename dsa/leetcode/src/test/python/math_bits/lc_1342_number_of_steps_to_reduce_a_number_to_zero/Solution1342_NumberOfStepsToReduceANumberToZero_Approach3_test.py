import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1342_number_of_steps_to_reduce_a_number_to_zero/python'))

import pytest

from Solution1342_NumberOfStepsToReduceANumberToZero_Approach3 import Solution1342_NumberOfStepsToReduceANumberToZero_Approach3


def test_example1():
    assert Solution1342_NumberOfStepsToReduceANumberToZero_Approach3().numberOfSteps(14) == 6


def test_example2():
    assert Solution1342_NumberOfStepsToReduceANumberToZero_Approach3().numberOfSteps(8) == 4


def test_example3():
    assert Solution1342_NumberOfStepsToReduceANumberToZero_Approach3().numberOfSteps(123) == 12
