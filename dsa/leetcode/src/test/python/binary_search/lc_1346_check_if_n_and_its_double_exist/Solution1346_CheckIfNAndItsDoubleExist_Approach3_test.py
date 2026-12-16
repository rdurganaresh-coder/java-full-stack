import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1346_check_if_n_and_its_double_exist/python'))

import pytest

from Solution1346_CheckIfNAndItsDoubleExist_Approach3 import Solution1346_CheckIfNAndItsDoubleExist_Approach3


def test_example1():
    assert Solution1346_CheckIfNAndItsDoubleExist_Approach3().checkIfExist([10, 2, 5, 3]) == True


def test_example2():
    assert Solution1346_CheckIfNAndItsDoubleExist_Approach3().checkIfExist([3, 1, 7, 11]) == False
