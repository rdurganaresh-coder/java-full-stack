import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2746_decremental_string_concatenation/python'))

import pytest

from Solution2746_DecrementalStringConcatenation import Solution2746_DecrementalStringConcatenation


def test_example1():
    assert Solution2746_DecrementalStringConcatenation().minimizeConcatenatedLength(['aa', 'ab', 'bc']) == 4


def test_example2():
    assert Solution2746_DecrementalStringConcatenation().minimizeConcatenatedLength(['ab', 'b']) == 2


def test_example3():
    assert Solution2746_DecrementalStringConcatenation().minimizeConcatenatedLength(['aaa', 'c', 'aba']) == 6
