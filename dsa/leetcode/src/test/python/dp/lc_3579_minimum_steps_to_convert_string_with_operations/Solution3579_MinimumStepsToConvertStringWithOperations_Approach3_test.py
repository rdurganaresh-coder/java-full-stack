import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3579_minimum_steps_to_convert_string_with_operations/python'))

import pytest

from Solution3579_MinimumStepsToConvertStringWithOperations_Approach3 import Solution3579_MinimumStepsToConvertStringWithOperations_Approach3


def test_example1():
    assert Solution3579_MinimumStepsToConvertStringWithOperations_Approach3().minOperations('abcdf', 'dacbe') == 4


def test_example2():
    assert Solution3579_MinimumStepsToConvertStringWithOperations_Approach3().minOperations('abceded', 'baecfef') == 4


def test_example3():
    assert Solution3579_MinimumStepsToConvertStringWithOperations_Approach3().minOperations('abcdef', 'fedabc') == 2
