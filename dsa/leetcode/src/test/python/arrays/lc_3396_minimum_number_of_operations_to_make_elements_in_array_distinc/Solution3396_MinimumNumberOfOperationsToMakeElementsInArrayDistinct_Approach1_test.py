import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3396_minimum_number_of_operations_to_make_elements_in_array_distinc/python'))

import pytest

from Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1 import Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1


def test_example1():
    assert Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1().minimumOperations([1, 2, 3, 4, 2, 3, 3, 5, 7]) == 2


def test_example2():
    assert Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1().minimumOperations([4, 5, 6, 4, 4]) == 2


def test_example3():
    assert Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1().minimumOperations([6, 7, 8, 9]) == 0
