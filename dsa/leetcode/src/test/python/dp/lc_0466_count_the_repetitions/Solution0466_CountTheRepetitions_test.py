import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0466_count_the_repetitions/python'))

import pytest

from Solution0466_CountTheRepetitions import Solution0466_CountTheRepetitions


def test_example1():
    assert Solution0466_CountTheRepetitions().getMaxRepetitions('acb', 4, 'ab', 2) == 2


def test_example2():
    assert Solution0466_CountTheRepetitions().getMaxRepetitions('acb', 1, 'acb', 1) == 1
