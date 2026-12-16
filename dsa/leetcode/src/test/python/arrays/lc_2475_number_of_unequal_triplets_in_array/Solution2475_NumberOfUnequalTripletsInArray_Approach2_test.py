import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2475_number_of_unequal_triplets_in_array/python'))

import pytest

from Solution2475_NumberOfUnequalTripletsInArray_Approach2 import Solution2475_NumberOfUnequalTripletsInArray_Approach2


def test_example1():
    assert Solution2475_NumberOfUnequalTripletsInArray_Approach2().unequalTriplets([4, 4, 2, 4, 3]) == 3


def test_example2():
    assert Solution2475_NumberOfUnequalTripletsInArray_Approach2().unequalTriplets([1, 1, 1, 1, 1]) == 0
