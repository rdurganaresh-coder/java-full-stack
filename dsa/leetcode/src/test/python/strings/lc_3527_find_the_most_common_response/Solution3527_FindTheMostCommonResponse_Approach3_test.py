import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3527_find_the_most_common_response/python'))

import pytest

from Solution3527_FindTheMostCommonResponse_Approach3 import Solution3527_FindTheMostCommonResponse_Approach3


def test_example1():
    assert Solution3527_FindTheMostCommonResponse_Approach3().findCommonResponse([['good', 'ok', 'good', 'ok'], ['ok', 'bad', 'good', 'ok', 'ok'], ['good'], ['bad']]) == 'good'


def test_example2():
    assert Solution3527_FindTheMostCommonResponse_Approach3().findCommonResponse([['good', 'ok', 'good'], ['ok', 'bad'], ['bad', 'notsure'], ['great', 'good']]) == 'bad'
