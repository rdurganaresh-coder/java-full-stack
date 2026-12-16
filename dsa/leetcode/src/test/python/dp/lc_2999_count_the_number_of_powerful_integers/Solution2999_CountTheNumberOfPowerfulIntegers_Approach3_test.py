import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2999_count_the_number_of_powerful_integers/python'))

import pytest

from Solution2999_CountTheNumberOfPowerfulIntegers_Approach3 import Solution2999_CountTheNumberOfPowerfulIntegers_Approach3


def test_example1():
    assert Solution2999_CountTheNumberOfPowerfulIntegers_Approach3().numberOfPowerfulInt(1, 6000, 4, '124') == 5


def test_example2():
    assert Solution2999_CountTheNumberOfPowerfulIntegers_Approach3().numberOfPowerfulInt(15, 215, 6, '10') == 2


def test_example3():
    assert Solution2999_CountTheNumberOfPowerfulIntegers_Approach3().numberOfPowerfulInt(1000, 2000, 4, '3000') == 0
