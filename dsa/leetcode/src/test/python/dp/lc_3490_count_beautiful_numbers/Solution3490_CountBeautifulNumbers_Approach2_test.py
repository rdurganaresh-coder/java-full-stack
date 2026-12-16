import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3490_count_beautiful_numbers/python'))

import pytest

from Solution3490_CountBeautifulNumbers_Approach2 import Solution3490_CountBeautifulNumbers_Approach2


def test_example1():
    assert Solution3490_CountBeautifulNumbers_Approach2().beautifulNumbers(10, 20) == 2


def test_example2():
    assert Solution3490_CountBeautifulNumbers_Approach2().beautifulNumbers(1, 15) == 10
