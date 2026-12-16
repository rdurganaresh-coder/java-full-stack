import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2870_minimum_number_of_operations_to_make_array_empty/python'))

import pytest

from Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty import Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty


def test_example1():
    assert Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty().minOperations([2, 3, 3, 2, 2, 4, 2, 3, 4]) == 4


def test_example2():
    assert Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty().minOperations([2, 1, 2, 2, 3, 3]) == -1
