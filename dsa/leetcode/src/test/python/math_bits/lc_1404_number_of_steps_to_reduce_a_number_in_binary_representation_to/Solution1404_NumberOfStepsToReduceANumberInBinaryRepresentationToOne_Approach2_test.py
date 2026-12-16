import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1404_number_of_steps_to_reduce_a_number_in_binary_representation_to/python'))

import pytest

from Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2 import Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2


def test_example1():
    assert Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2().numSteps('1101') == 6


def test_example2():
    assert Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2().numSteps('10') == 1


def test_example3():
    assert Solution1404_NumberOfStepsToReduceANumberInBinaryRepresentationToOne_Approach2().numSteps('1') == 0
