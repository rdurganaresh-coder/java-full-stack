import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2009_minimum_number_of_operations_to_make_array_continuous/python'))

import pytest

from Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1 import Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1


def test_example1():
    assert Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1().minOperations([4, 2, 5, 3]) == 0


def test_example2():
    assert Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1().minOperations([1, 2, 3, 5, 6]) == 1


def test_example3():
    assert Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1().minOperations([1, 10, 100, 1000]) == 3
