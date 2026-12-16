import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii/python'))

import pytest

from Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1 import Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1


def test_example1():
    assert Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1().maxFrequency([1, 4, 5], 1, 2) == 2


def test_example2():
    assert Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1().maxFrequency([5, 11, 20, 20], 5, 1) == 2
