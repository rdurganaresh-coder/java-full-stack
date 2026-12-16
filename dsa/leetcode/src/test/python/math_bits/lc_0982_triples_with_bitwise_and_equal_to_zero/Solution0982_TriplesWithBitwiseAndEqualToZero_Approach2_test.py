import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0982_triples_with_bitwise_and_equal_to_zero/python'))

import pytest

from Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2 import Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2


def test_example1():
    assert Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2().countTriplets([2, 1, 3]) == 12


def test_example2():
    assert Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2().countTriplets([0, 0, 0]) == 27
