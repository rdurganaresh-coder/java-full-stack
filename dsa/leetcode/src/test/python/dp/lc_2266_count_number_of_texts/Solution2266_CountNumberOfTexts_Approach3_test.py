import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2266_count_number_of_texts/python'))

import pytest

from Solution2266_CountNumberOfTexts_Approach3 import Solution2266_CountNumberOfTexts_Approach3


def test_example1():
    assert Solution2266_CountNumberOfTexts_Approach3().countTexts('22233') == 8


def test_example2():
    assert Solution2266_CountNumberOfTexts_Approach3().countTexts('222222222222222222222222222222222222') == 82876089
