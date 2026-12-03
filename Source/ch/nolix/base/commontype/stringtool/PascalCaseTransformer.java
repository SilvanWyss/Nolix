/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.commontype.stringtool;

import ch.nolix.baseapi.commontype.charactertool.CharacterType;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.textcatalog.CharacterCatalog;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;

/**
 * @author Silvan Wyss
 */
public final class PascalCaseTransformer {
  /**
   * Prevents that an instance of the {@link PascalCaseTransformer} can be
   * created.
   */
  private PascalCaseTransformer() {
  }

  /**
   * @param string
   * @return the Pascal case representation of the given string
   */
  public static String toPascalCase(final String string) {
    if (string.isEmpty()) {
      return StringCatalog.EMPTY_STRING;
    }

    return toPascalCaseWhenIsNotEmpty(string);
  }

  /**
   * @param string
   * @return a Pascal case representation of the given string for the case that
   *         the given string is not empty
   */
  private static String toPascalCaseWhenIsNotEmpty(final String string) {
    final var stringBuilder = new StringBuilder();

    final var firstCharacter = string.charAt(0);
    final var firstCharacterType = CharacterType.ofCharacter(firstCharacter);
    switch (firstCharacterType) { // NOSONAR: A switch-statement allows to add probable additional cases.
      case LOWER_CASE_LETTER:
        stringBuilder.append(Character.toUpperCase(firstCharacter));
        break;
      default:
        stringBuilder.append(firstCharacter);
    }

    var previousCharacter = firstCharacter;
    var previousCharacterType = firstCharacterType;
    for (var i = 1; i < string.length(); i++) {
      final var character = string.charAt(i);
      final var characterType = CharacterType.ofCharacter(character);

      switch (characterType) {
        case LOWER_CASE_LETTER:
          stringBuilder.append(
            getTargetCharacterWhenSourceCharacterIsNotAtBeginAndLowerCaseLetter(character, previousCharacter,
              previousCharacterType));
          break;
        case UPPER_CASE_LETTER:
          stringBuilder.append(
            getTargetCharacterWhenSourceCharacterIsNotAtBeginAndUpperCaseLetter(
              character, previousCharacter, previousCharacterType));
          break;
        case DIGIT:
          stringBuilder.append(character);
          break;
        case OTHER:
          if (character != CharacterCatalog.UNDERSCORE) {
            stringBuilder.append(character);
          }
          break;
        default:
          throw InvalidArgumentException.forArgument(characterType);
      }

      previousCharacter = character;
      previousCharacterType = characterType;
    }

    return stringBuilder.toString();
  }

  /**
   * @param sourceCharacter
   * @param previousCharacter
   * @param previousCharacterType
   * @return the target character for the given sourceCharacter for the case
   *         that the given sourceCharacter is not at the begin and is a lower
   *         case letter
   */
  private static char getTargetCharacterWhenSourceCharacterIsNotAtBeginAndLowerCaseLetter(
    final char sourceCharacter,
    final char previousCharacter,
    final CharacterType previousCharacterType) {
    if (previousCharacterType == CharacterType.DIGIT
    || previousCharacter == CharacterCatalog.UNDERSCORE
    || previousCharacterType == CharacterType.OTHER) {
      return Character.toUpperCase(sourceCharacter);
    }

    return sourceCharacter;
  }

  /**
   * @param sourceCharacter
   * @param previousCharacter
   * @param previousCharacterType
   * @return the target character for the given sourceCharacter for the case
   *         that the given sourceCharacter is not at the begin and is an upper
   *         case letter
   */
  private static char getTargetCharacterWhenSourceCharacterIsNotAtBeginAndUpperCaseLetter(
    final char sourceCharacter,
    final char previousCharacter,
    final CharacterType previousCharacterType) {
    if (previousCharacterType == CharacterType.LOWER_CASE_LETTER
    || previousCharacterType == CharacterType.DIGIT
    || previousCharacter == CharacterCatalog.UNDERSCORE
    || previousCharacterType == CharacterType.OTHER) {
      return sourceCharacter;
    }

    return Character.toLowerCase(sourceCharacter);
  }
}
