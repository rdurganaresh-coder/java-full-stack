import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2784_check_if_array_is_good/python'))

import pytest

from Solution2784_CheckIfArrayIsGood_Approach2 import Solution2784_CheckIfArrayIsGood_Approach2


def test_example1():
    assert Solution2784_CheckIfArrayIsGood_Approach2().isGood([2, 1, 3]) == False


def test_example2():
    assert Solution2784_CheckIfArrayIsGood_Approach2().isGood([1, 3, 3, 2]) == True


def test_example3():
    assert Solution2784_CheckIfArrayIsGood_Approach2().isGood([1, 1]) == True


def test_example4():
    assert Solution2784_CheckIfArrayIsGood_Approach2().isGood([3, 4, 4, 1, 2, 1]) == False
