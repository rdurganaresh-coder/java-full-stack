import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2719_count_of_integers/python'))

import pytest

from Solution2719_CountOfIntegers_Approach2 import Solution2719_CountOfIntegers_Approach2


def test_example1():
    assert Solution2719_CountOfIntegers_Approach2().count('1', '12', 1, 8) == 11


def test_example2():
    assert Solution2719_CountOfIntegers_Approach2().count('1', '5', 1, 5) == 5
