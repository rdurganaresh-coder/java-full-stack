import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3016_minimum_number_of_pushes_to_type_word_ii/python'))

import pytest

from Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2 import Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2


def test_example1():
    assert Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2().minimumPushes('abcde') == 5


def test_example2():
    assert Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2().minimumPushes('xyzxyzxyzxyz') == 12


def test_example3():
    assert Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2().minimumPushes('aabbccddeeffgghhiiiiii') == 24
