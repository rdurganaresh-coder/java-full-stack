import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2224_minimum_number_of_operations_to_convert_time/python'))

import pytest

from Solution2224_MinimumNumberOfOperationsToConvertTime import Solution2224_MinimumNumberOfOperationsToConvertTime


def test_example1():
    assert Solution2224_MinimumNumberOfOperationsToConvertTime().convertTime('02:30', '04:35') == 3


def test_example2():
    assert Solution2224_MinimumNumberOfOperationsToConvertTime().convertTime('11:00', '11:01') == 1
