import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3020_find_the_maximum_number_of_elements_in_subset/python'))

import pytest

from Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1 import Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1


def test_example1():
    assert Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1().maximumLength([5, 4, 1, 2, 2]) == 3


def test_example2():
    assert Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1().maximumLength([1, 3, 2, 4]) == 1
