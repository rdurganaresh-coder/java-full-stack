import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3122_minimum_number_of_operations_to_satisfy_conditions/python'))

import pytest

from Solution3122_MinimumNumberOfOperationsToSatisfyConditions import Solution3122_MinimumNumberOfOperationsToSatisfyConditions


def test_example1():
    assert Solution3122_MinimumNumberOfOperationsToSatisfyConditions().minimumOperations([[1, 0, 2], [1, 0, 2]]) == 0


def test_example2():
    assert Solution3122_MinimumNumberOfOperationsToSatisfyConditions().minimumOperations([[1, 1, 1], [0, 0, 0]]) == 3


def test_example3():
    assert Solution3122_MinimumNumberOfOperationsToSatisfyConditions().minimumOperations([[1], [2], [3]]) == 2
