import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2251_number_of_flowers_in_full_bloom/python'))

import pytest

from Solution2251_NumberOfFlowersInFullBloom_Approach3 import Solution2251_NumberOfFlowersInFullBloom_Approach3


def test_example1():
    assert Solution2251_NumberOfFlowersInFullBloom_Approach3().fullBloomFlowers([[1, 6], [3, 7], [9, 12], [4, 13]], [2, 3, 7, 11]) == [1, 2, 2, 2]


def test_example2():
    assert Solution2251_NumberOfFlowersInFullBloom_Approach3().fullBloomFlowers([[1, 10], [3, 3]], [3, 3, 2]) == [2, 2, 1]
