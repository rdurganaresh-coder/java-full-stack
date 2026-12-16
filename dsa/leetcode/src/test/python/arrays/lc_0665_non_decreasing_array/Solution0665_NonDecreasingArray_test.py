import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0665_non_decreasing_array/python'))

import pytest

from Solution0665_NonDecreasingArray import Solution0665_NonDecreasingArray


def test_example1():
    assert Solution0665_NonDecreasingArray().checkPossibility([4, 2, 3]) == True


def test_example2():
    assert Solution0665_NonDecreasingArray().checkPossibility([4, 2, 1]) == False
