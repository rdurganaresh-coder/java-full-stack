import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2315_count_asterisks/python'))

import pytest

from Solution2315_CountAsterisks import Solution2315_CountAsterisks


def test_example1():
    assert Solution2315_CountAsterisks().countAsterisks('l|*e*et|c**o|*de|') == 2


def test_example2():
    assert Solution2315_CountAsterisks().countAsterisks('iamprogrammer') == 0


def test_example3():
    assert Solution2315_CountAsterisks().countAsterisks('yo|uar|e**|b|e***au|tifu|l') == 5
