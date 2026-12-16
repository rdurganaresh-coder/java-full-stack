import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3346_maximum_frequency_of_an_element_after_performing_operations_i/python'))

import pytest

from Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3 import Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3


def test_example1():
    assert Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3().maxFrequency([1, 4, 5], 1, 2) == 2


def test_example2():
    assert Solution3346_MaximumFrequencyOfAnElementAfterPerformingOperationsI_Approach3().maxFrequency([5, 11, 20, 20], 5, 1) == 2
