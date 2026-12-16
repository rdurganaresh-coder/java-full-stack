import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2529_maximum_count_of_positive_integer_and_negative_integer/python'))

import pytest

from Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2 import Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2


def test_example1():
    assert Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2().maximumCount([-2, -1, -1, 1, 2, 3]) == 3


def test_example2():
    assert Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2().maximumCount([-3, -2, -1, 0, 0, 1, 2]) == 3


def test_example3():
    assert Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2().maximumCount([5, 20, 66, 1314]) == 4
