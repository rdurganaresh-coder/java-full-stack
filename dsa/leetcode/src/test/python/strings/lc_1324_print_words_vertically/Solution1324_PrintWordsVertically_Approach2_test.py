import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1324_print_words_vertically/python'))

import pytest

from Solution1324_PrintWordsVertically_Approach2 import Solution1324_PrintWordsVertically_Approach2


def test_example1():
    assert Solution1324_PrintWordsVertically_Approach2().printVertically('HOW ARE YOU') == ['HAY', 'ORO', 'WEU']


def test_example2():
    assert Solution1324_PrintWordsVertically_Approach2().printVertically('TO BE OR NOT TO BE') == ['TBONTB', 'OEROOE', '   T']


def test_example3():
    assert Solution1324_PrintWordsVertically_Approach2().printVertically('CONTEST IS COMING') == ['CIC', 'OSO', 'N M', 'T I', 'E N', 'S G', 'T']
