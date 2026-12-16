import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0948_bag_of_tokens/python'))

import pytest

from Solution0948_BagOfTokens_Approach3 import Solution0948_BagOfTokens_Approach3


def test_example1():
    assert Solution0948_BagOfTokens_Approach3().bagOfTokensScore([100], 50) == 0


def test_example2():
    assert Solution0948_BagOfTokens_Approach3().bagOfTokensScore([200, 100], 150) == 1


def test_example3():
    assert Solution0948_BagOfTokens_Approach3().bagOfTokensScore([100, 200, 300, 400], 200) == 2
