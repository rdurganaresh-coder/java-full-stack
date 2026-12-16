import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0287_find_the_duplicate_number/python'))

import pytest

from Solution0287_FindTheDuplicateNumber_Approach2 import Solution0287_FindTheDuplicateNumber_Approach2


def test_example1():
    assert Solution0287_FindTheDuplicateNumber_Approach2().findDuplicate([1, 3, 4, 2, 2]) == 2


def test_example2():
    assert Solution0287_FindTheDuplicateNumber_Approach2().findDuplicate([3, 1, 3, 4, 2]) == 3


def test_example3():
    assert Solution0287_FindTheDuplicateNumber_Approach2().findDuplicate([3, 3, 3, 3, 3]) == 3
