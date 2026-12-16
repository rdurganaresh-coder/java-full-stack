import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3514_number_of_unique_xor_triplets_ii/python'))

import pytest

from Solution3514_NumberOfUniqueXorTripletsIi_Approach1 import Solution3514_NumberOfUniqueXorTripletsIi_Approach1


def test_example1():
    assert Solution3514_NumberOfUniqueXorTripletsIi_Approach1().uniqueXorTriplets([1, 3]) == 2


def test_example2():
    assert Solution3514_NumberOfUniqueXorTripletsIi_Approach1().uniqueXorTriplets([6, 7, 8, 9]) == 4
