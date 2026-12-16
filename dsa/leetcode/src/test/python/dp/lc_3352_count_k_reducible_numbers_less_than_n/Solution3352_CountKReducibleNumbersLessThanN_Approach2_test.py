import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3352_count_k_reducible_numbers_less_than_n/python'))

import pytest

from Solution3352_CountKReducibleNumbersLessThanN_Approach2 import Solution3352_CountKReducibleNumbersLessThanN_Approach2


def test_example1():
    assert Solution3352_CountKReducibleNumbersLessThanN_Approach2().countKReducibleNumbers('111', 1) == 3


def test_example2():
    assert Solution3352_CountKReducibleNumbersLessThanN_Approach2().countKReducibleNumbers('1000', 2) == 6


def test_example3():
    assert Solution3352_CountKReducibleNumbersLessThanN_Approach2().countKReducibleNumbers('1', 3) == 0
