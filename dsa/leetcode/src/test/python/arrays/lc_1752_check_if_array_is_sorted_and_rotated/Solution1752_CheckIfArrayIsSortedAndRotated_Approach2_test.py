import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1752_check_if_array_is_sorted_and_rotated/python'))

import pytest

from Solution1752_CheckIfArrayIsSortedAndRotated_Approach2 import Solution1752_CheckIfArrayIsSortedAndRotated_Approach2


def test_example1():
    assert Solution1752_CheckIfArrayIsSortedAndRotated_Approach2().check([3, 4, 5, 1, 2]) == True


def test_example2():
    assert Solution1752_CheckIfArrayIsSortedAndRotated_Approach2().check([2, 1, 3, 4]) == False


def test_example3():
    assert Solution1752_CheckIfArrayIsSortedAndRotated_Approach2().check([1, 2, 3]) == True
