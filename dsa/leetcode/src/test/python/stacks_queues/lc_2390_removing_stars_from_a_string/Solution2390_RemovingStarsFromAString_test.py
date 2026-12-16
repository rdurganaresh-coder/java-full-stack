import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2390_removing_stars_from_a_string/python'))

import pytest

from Solution2390_RemovingStarsFromAString import Solution2390_RemovingStarsFromAString


def test_example1():
    assert Solution2390_RemovingStarsFromAString().removeStars('leet**cod*e') == 'lecoe'


def test_example2():
    assert Solution2390_RemovingStarsFromAString().removeStars('erase*****') == ''
