import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3397_maximum_number_of_distinct_elements_after_operations/python'))

import pytest

from Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3 import Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3


def test_example1():
    assert Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3().maxDistinctElements([1, 2, 2, 3, 3, 4], 2) == 6


def test_example2():
    assert Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach3().maxDistinctElements([4, 4, 4, 4], 1) == 3
