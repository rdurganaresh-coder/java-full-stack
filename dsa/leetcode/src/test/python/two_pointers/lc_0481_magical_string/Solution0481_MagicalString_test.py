import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0481_magical_string/python'))

import pytest

from Solution0481_MagicalString import Solution0481_MagicalString


def test_example1():
    assert Solution0481_MagicalString().magicalString(6) == 3


def test_example2():
    assert Solution0481_MagicalString().magicalString(1) == 1
