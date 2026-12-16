import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3513_number_of_unique_xor_triplets_i/python'))

import pytest

from Solution3513_NumberOfUniqueXorTripletsI_Approach2 import Solution3513_NumberOfUniqueXorTripletsI_Approach2


def test_example1():
    assert Solution3513_NumberOfUniqueXorTripletsI_Approach2().uniqueXorTriplets([1, 2]) == 2


def test_example2():
    assert Solution3513_NumberOfUniqueXorTripletsI_Approach2().uniqueXorTriplets([3, 1, 2]) == 4
