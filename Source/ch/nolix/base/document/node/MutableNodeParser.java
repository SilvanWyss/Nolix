/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.document.node;

import ch.nolix.baseapi.document.node.IMutableNode;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.UnrepresentingArgumentException;
import ch.nolix.baseapi.generalcatalog.textcatalog.CharacterCatalog;

/**
 * Of the {@link MutableNodeParser} an instance cannot be created.
 * 
 * @author Silvan Wyss
 */
public final class MutableNodeParser {
  /**
   * Prevents that an instance of the {@link MutableNodeParser} can be created.
   */
  private MutableNodeParser() {
  }

  /**
   * Resets the given mutableNode from the given string.
   * 
   * @param mutableNode
   * @param string
   * @throws RuntimeException if the given string does not represent a node
   */
  public static void resetMutableNodeFromString(final IMutableNode<?> mutableNode, final String string) {
    mutableNode.reset();

    final var stringEndIndex = string.length() - 1;

    if (setMutableNodeFromStringAndStartIndexAndGetEndIndex(mutableNode, string, 0) != stringEndIndex) {
      mutableNode.reset();

      throw UnrepresentingArgumentException.forArgumentAndType(string, ImmutableNode.class);
    }
  }

  /**
   * Sets the given mutableNode from the given string, starting at the given
   * startIndex.
   * 
   * @param mutableNode
   * @param string
   * @param startIndex
   * @return the index after the parsed part of the given string
   */
  private static int setMutableNodeFromStringAndStartIndexAndGetEndIndex(
    final IMutableNode<?> mutableNode,
    final String string,
    final int startIndex) {
    final var headerLength = getHeaderLengthFromStringAndStartIndex(string, startIndex);

    if (headerLength > 0) {
      final var header = //
      AbstractNode.getOriginStringFromEscapeString(string.substring(startIndex, startIndex + headerLength));

      mutableNode.setHeader(header);
    }

    var index = startIndex + headerLength;

    if (index == string.length()) {
      return index - 1;
    }

    final var character = string.charAt(index);

    if (character == CharacterCatalog.COMMA || character == CharacterCatalog.CLOSED_BRACKET) {
      return index - 1;
    }

    if (index < string.length()) {
      var node = MutableNode.createEmpty();
      index = setMutableNodeFromStringAndStartIndexAndGetEndIndex(node, string, index + 1) + 1;
      mutableNode.addChildNode(node);
    }

    while (index < string.length()) {
      switch (string.charAt(index)) {
        case CharacterCatalog.COMMA:
          var node = MutableNode.createEmpty();
          index = setMutableNodeFromStringAndStartIndexAndGetEndIndex(node, string, index + 1) + 1;
          mutableNode.addChildNode(node);
          break;
        case CharacterCatalog.CLOSED_BRACKET:
          return index;
        default:
      }
    }

    throw UnrepresentingArgumentException.forArgumentAndType(string, ImmutableNode.class);
  }

  /**
   * @param string
   * @param startIndex
   * @return the length of the header in the given string that starts at the
   *         given startIndex
   */
  private static int getHeaderLengthFromStringAndStartIndex(final String string, final int startIndex) {
    for (var index = startIndex; index < string.length(); index++) {
      final var character = string.charAt(index);

      if (character == CharacterCatalog.OPEN_BRACKET
      || character == CharacterCatalog.COMMA
      || character == CharacterCatalog.CLOSED_BRACKET) {
        return index - startIndex;
      }
    }

    return string.length() - startIndex;
  }
}
