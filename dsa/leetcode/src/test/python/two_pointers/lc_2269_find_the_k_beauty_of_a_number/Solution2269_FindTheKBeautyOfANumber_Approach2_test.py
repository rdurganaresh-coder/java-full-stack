import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2269_find_the_k_beauty_of_a_number/python'))

import pytest

from Solution2269_FindTheKBeautyOfANumber_Approach2 import Solution2269_FindTheKBeautyOfANumber_Approach2


def test_example1():
    assert Solution2269_FindTheKBeautyOfANumber_Approach2().divisorSubstrings(240, 2) == 2


def test_example2():
    assert Solution2269_FindTheKBeautyOfANumber_Approach2().divisorSubstrings(430043, 2) == 2
