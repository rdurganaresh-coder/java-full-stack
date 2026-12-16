import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0824_goat_latin/python'))

import pytest

from Solution0824_GoatLatin_Approach2 import Solution0824_GoatLatin_Approach2


def test_example1():
    assert Solution0824_GoatLatin_Approach2().toGoatLatin('I speak Goat Latin') == 'Imaa peaksmaaa oatGmaaaa atinLmaaaaa'


def test_example2():
    assert Solution0824_GoatLatin_Approach2().toGoatLatin('The quick brown fox jumped over the lazy dog') == 'heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa azylmaaaaaaaaa ogdmaaaaaaaaaa'
