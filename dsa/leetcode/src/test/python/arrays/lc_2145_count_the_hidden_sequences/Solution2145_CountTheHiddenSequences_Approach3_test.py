import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2145_count_the_hidden_sequences/python'))

import pytest

from Solution2145_CountTheHiddenSequences_Approach3 import Solution2145_CountTheHiddenSequences_Approach3


def test_example1():
    assert Solution2145_CountTheHiddenSequences_Approach3().numberOfArrays([1, -3, 4], 1, 6) == 2


def test_example2():
    assert Solution2145_CountTheHiddenSequences_Approach3().numberOfArrays([3, -4, 5, 1, -2], -4, 5) == 4


def test_example3():
    assert Solution2145_CountTheHiddenSequences_Approach3().numberOfArrays([4, -7, 2], 3, 6) == 0
