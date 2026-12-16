import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3014_minimum_number_of_pushes_to_type_word_i/python'))

import pytest

from Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3 import Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3


def test_example1():
    assert Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3().minimumPushes('abcde') == 5


def test_example2():
    assert Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3().minimumPushes('xycdefghij') == 12
