/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.web.htmlmodel;

import ch.nolix.baseapi.web.htmlmodel.IHtmlElement;

/**
 * @author Silvan Wyss
 */
public final class HtmlElementStringRepresentator {
  /**
   * Prevents that an instance of the {@link HtmlElementStringRepresentator} can
   * be created.
   */
  private HtmlElementStringRepresentator() {
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the given htmlElement
   */
  public static String toString(final IHtmlElement htmlElement) {
    if (!htmlElement.containsChildElements()) {
      return toStringWhenDoesNotContainChildElements(htmlElement);
    }

    return toStringWhenContainsChildElements(htmlElement);
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the given htmlElement for the case
   *         that the given htmlElement does not contain child elements
   */
  private static String toStringWhenDoesNotContainChildElements(final IHtmlElement htmlElement) {
    if (htmlElement.getInnerText().isEmpty()) {
      return toStringWhenDoesNotContainChildElementsAndHasEmptyInnerText(htmlElement);
    }

    return toStringWhenDoesNotContainChildElementsAndHasNonEmptyInnerText(htmlElement);
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the given htmlElement for the case
   *         that the given htmlElement does not contain child elements and has an
   *         empty inner text
   */
  private static String toStringWhenDoesNotContainChildElementsAndHasEmptyInnerText(final IHtmlElement htmlElement) {
    if (!htmlElement.containsAttributes()) {
      return "<" + htmlElement.getType() + " />";
    }

    return "<" + htmlElement.getType() + " " + getAttributesAsString(htmlElement) + " />";
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the given htmlElement for the case
   *         that the given htmlElement does not contain child elements and has a
   *         non-empty inner text
   */
  private static String toStringWhenDoesNotContainChildElementsAndHasNonEmptyInnerText(final IHtmlElement htmlElement) {
    if (!htmlElement.containsAttributes()) {
      return "<" + htmlElement.getType() + ">" + htmlElement.getInnerText() + "</" + htmlElement.getType() + ">";
    }

    return //
    "<"
    + htmlElement.getType()
    + " "
    + getAttributesAsString(htmlElement)
    + ">"
    + htmlElement.getInnerText()
    + "</"
    + htmlElement.getType()
    + ">";
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the given htmlElement for the case
   *         that the given htmlElement contains child elements
   */
  private static String toStringWhenContainsChildElements(final IHtmlElement htmlElement) {
    if (htmlElement.getInnerText().isEmpty()) {
      return toStringWhenContainsChildElementsAndHasEmptyInnerText(htmlElement);
    }

    return toStringWhenContainsChildElementsAndHasNonEmptyInnerText(htmlElement);
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the given htmlElement for the case
   *         that the given htmlElement contains child elements and has an empty
   *         inner text
   */
  private static String toStringWhenContainsChildElementsAndHasEmptyInnerText(final IHtmlElement htmlElement) {
    if (!htmlElement.containsAttributes()) {
      return //
      "<"
      + htmlElement.getType()
      + ">"
      + getChildElementsAsString(htmlElement)
      + "</"
      + htmlElement.getType()
      + ">";
    }

    return //
    "<"
    + htmlElement.getType()
    + " "
    + getAttributesAsString(htmlElement)
    + ">"
    + getChildElementsAsString(htmlElement)
    + "</"
    + htmlElement.getType()
    + ">";
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the given htmlElement for the case
   *         that the given htmlElement contains child elements and has a
   *         non-empty inner text
   */
  private static String toStringWhenContainsChildElementsAndHasNonEmptyInnerText(final IHtmlElement htmlElement) {
    if (!htmlElement.containsAttributes()) {
      return //
      "<"
      + htmlElement.getType()
      + ">" + htmlElement.getInnerText()
      + getChildElementsAsString(htmlElement)
      + "</"
      + htmlElement.getType()
      + ">";
    }

    return //
    "<"
    + htmlElement.getType()
    + " "
    + getAttributesAsString(htmlElement)
    + ">"
    + htmlElement.getInnerText()
    + getChildElementsAsString(htmlElement)
    + "</"
    + htmlElement.getType()
    + ">";
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the child elements of the given
   *         htmlElement
   */
  private static String getChildElementsAsString(final IHtmlElement htmlElement) {
    return htmlElement.getChildElements().toStringWithDelimiter("");
  }

  /**
   * @param htmlElement
   * @return a {@link String} representation of the attributes of the given
   *         htmlElement
   */
  private static String getAttributesAsString(final IHtmlElement htmlElement) {
    return htmlElement.getAttributes().toStringWithDelimiter(" ");
  }
}
