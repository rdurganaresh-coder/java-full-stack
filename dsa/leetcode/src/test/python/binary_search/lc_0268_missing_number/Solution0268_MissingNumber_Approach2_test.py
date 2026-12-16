import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0268_missing_number/python'))

import pytest

from Solution0268_MissingNumber_Approach2 import Solution0268_MissingNumber_Approach2


def test_example1():
    assert Solution0268_MissingNumber_Approach2().missingNumber([3, 0, 1]) == 2


def test_example2():
    assert Solution0268_MissingNumber_Approach2().missingNumber([0, 1]) == 2


def test_example3():
    assert Solution0268_MissingNumber_Approach2().missingNumber([9, 6, 4, 2, 3, 5, 7, 0, 1]) == 8
