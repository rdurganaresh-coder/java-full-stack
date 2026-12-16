import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2582_pass_the_pillow/python'))

import pytest

from Solution2582_PassThePillow_Approach1 import Solution2582_PassThePillow_Approach1


def test_example1():
    assert Solution2582_PassThePillow_Approach1().passThePillow(4, 5) == 2


def test_example2():
    assert Solution2582_PassThePillow_Approach1().passThePillow(3, 2) == 3
