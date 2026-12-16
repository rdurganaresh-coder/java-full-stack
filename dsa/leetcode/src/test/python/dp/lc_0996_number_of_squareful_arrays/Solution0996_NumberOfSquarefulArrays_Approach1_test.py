import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0996_number_of_squareful_arrays/python'))

import pytest

from Solution0996_NumberOfSquarefulArrays_Approach1 import Solution0996_NumberOfSquarefulArrays_Approach1


def test_example1():
    assert Solution0996_NumberOfSquarefulArrays_Approach1().numSquarefulPerms([1, 17, 8]) == 2


def test_example2():
    assert Solution0996_NumberOfSquarefulArrays_Approach1().numSquarefulPerms([2, 2, 2]) == 1
