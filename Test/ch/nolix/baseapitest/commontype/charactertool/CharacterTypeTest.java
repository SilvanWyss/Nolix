/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapitest.commontype.charactertool;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.baseapi.commontype.charactertool.CharacterType;

/**
 * @author Silvan Wyss
 */
final class CharacterTypeTest {
  @Test
  void testCase_ofCharacter_whenGivenCharacterIsALowerCaseLetter() { // NOSONAR: The number of assertions makes sense.
    assertThat(CharacterType.ofCharacter('a')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('b')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('c')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('d')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('e')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('f')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('g')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('h')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('i')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('j')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('k')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('l')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('m')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('n')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('o')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('p')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('q')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('r')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('s')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('t')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('u')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('v')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('w')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('x')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('y')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('z')).is(CharacterType.LOWER_CASE_LETTER);

    assertThat(CharacterType.ofCharacter('ä')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('ö')).is(CharacterType.LOWER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('ü')).is(CharacterType.LOWER_CASE_LETTER);
  }

  @Test
  void testCase_ofCharacter_whenGivenCharacterIsANumber() {
    assertThat(CharacterType.ofCharacter('0')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('1')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('2')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('3')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('4')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('5')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('6')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('7')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('8')).is(CharacterType.DIGIT);
    assertThat(CharacterType.ofCharacter('9')).is(CharacterType.DIGIT);
  }

  @Test
  void testCase_ofCharacter_whenGivenCharacterIsAnUpperCaseLetter() { // NOSONAR: The number of assertions makes sense.
    assertThat(CharacterType.ofCharacter('A')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('B')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('C')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('D')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('E')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('F')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('G')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('H')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('I')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('J')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('K')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('L')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('M')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('N')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('O')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('P')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('Q')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('R')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('S')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('T')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('U')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('V')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('W')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('X')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('Y')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('Z')).is(CharacterType.UPPER_CASE_LETTER);

    assertThat(CharacterType.ofCharacter('Ä')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('Ö')).is(CharacterType.UPPER_CASE_LETTER);
    assertThat(CharacterType.ofCharacter('Ü')).is(CharacterType.UPPER_CASE_LETTER);
  }

  @Test
  void testCase_ofCharacter_whenGivenCharacterIsASpecialCharacter() {
    assertThat(CharacterType.ofCharacter('.')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter(',')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter(':')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter(';')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('?')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('!')).is(CharacterType.OTHER);

    assertThat(CharacterType.ofCharacter('+')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('-')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('*')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('/')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('^')).is(CharacterType.OTHER);

    assertThat(CharacterType.ofCharacter('(')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter(')')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('[')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter(']')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('{')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('}')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('{')).is(CharacterType.OTHER);

    assertThat(CharacterType.ofCharacter('§')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('@')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('#')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('%')).is(CharacterType.OTHER);
    assertThat(CharacterType.ofCharacter('&')).is(CharacterType.OTHER);
  }
}
