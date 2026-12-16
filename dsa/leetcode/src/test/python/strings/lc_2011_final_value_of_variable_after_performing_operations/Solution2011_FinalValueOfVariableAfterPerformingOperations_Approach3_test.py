import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2011_final_value_of_variable_after_performing_operations/python'))

import pytest

from Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3 import Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3


def test_example1():
    assert Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3().finalValueAfterOperations(['--X', 'X++', 'X++']) == 1


def test_example2():
    assert Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3().finalValueAfterOperations(['++X', '++X', 'X++']) == 3


def test_example3():
    assert Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3().finalValueAfterOperations(['X++', '++X', '--X', 'X--']) == 0
