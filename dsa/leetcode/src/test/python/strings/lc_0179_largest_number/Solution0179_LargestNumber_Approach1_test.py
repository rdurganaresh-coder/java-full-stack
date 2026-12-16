import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0179_largest_number/python'))

import pytest

from Solution0179_LargestNumber_Approach1 import Solution0179_LargestNumber_Approach1


def test_example1():
    assert Solution0179_LargestNumber_Approach1().largestNumber([10, 2]) == '210'


def test_example2():
    assert Solution0179_LargestNumber_Approach1().largestNumber([3, 30, 34, 5, 9]) == '9534330'
