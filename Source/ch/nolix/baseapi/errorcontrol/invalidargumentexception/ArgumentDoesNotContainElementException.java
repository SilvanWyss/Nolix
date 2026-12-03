/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.errorcontrol.invalidargumentexception;

import ch.nolix.baseapi.errorcontrol.exceptionargumentbox.ArgumentNameDto;
import ch.nolix.baseapi.errorcontrol.exceptionargumentbox.ErrorPredicateDto;

/**
 * A {@link ArgumentDoesNotContainElementException} is a
 * {@link AbstractInvalidArgumentException} that is supposed to be thrown when a
 * given argument does undesirably not contain a given element.
 * 
 * @author Silvan Wyss
 */
@SuppressWarnings("serial")
public final class ArgumentDoesNotContainElementException extends AbstractInvalidArgumentException {
  private static final String DEFAULT_ELEMENT_NAME = "element";

  /**
   * Creates a new {@link ArgumentDoesNotContainElementException} for the given
   * argument.
   * 
   * @param argument - Can be null.
   */
  private ArgumentDoesNotContainElementException(final Object argument) {
    super(argument, new ErrorPredicateDto("does not contain such an element"));
  }

  /**
   * Creates a new {@link ArgumentDoesNotContainElementException} for the given
   * argument and element.
   * 
   * @param argument - Can be null
   * @param element  - Can be null.
   */
  private ArgumentDoesNotContainElementException(final Object argument, final Object element) {
    super(argument, new ErrorPredicateDto("does not contain the given " + getNameOfElement(element)));
  }

  /**
   * Creates a new {@link ArgumentDoesNotContainElementException} with the given
   * argument, argumentName and errorPredicateDto.
   * 
   * @param argument
   * @param argumentName
   * @param errorPredicateDto
   */
  private ArgumentDoesNotContainElementException(
    final Object argument,
    final String argumentName,
    final ErrorPredicateDto errorPredicateDto) {
    super(argument, new ArgumentNameDto(argumentName), errorPredicateDto);
  }

  /**
   * Creates a new {@link ArgumentDoesNotContainElementException} for the given
   * argument, argumentName and element.
   * 
   * @param argument     - Can be null
   * @param argumentName
   * @param element      - Can be null
   * @throws RuntimeException if the given argumentName is null or blank
   */
  private ArgumentDoesNotContainElementException(
    final Object argument,
    final String argumentName,
    final Object element) {
    super(
      argument,
      new ArgumentNameDto(argumentName),
      new ErrorPredicateDto("does not contain the given " + getNameOfElement(element)));
  }

  /**
   * @param argument - Can be null
   * @return a new {@link ArgumentDoesNotContainElementException} for the given
   *         argument
   */
  public static ArgumentDoesNotContainElementException forArgument(final Object argument) {
    return new ArgumentDoesNotContainElementException(argument);
  }

  /**
   * @param argument     - Can be null
   * @param argumentName
   * @param element      - Can be null
   * @return a new {@link ArgumentDoesNotContainElementException} for the given
   *         argument, argumentName and element
   * @throws RuntimeException if the given argumentName is null or blank
   */
  public static ArgumentDoesNotContainElementException forArgumentAndArgumentNameAndElement(
    final Object argument,
    final String argumentName,
    final Object element) {
    return new ArgumentDoesNotContainElementException(argument, argumentName, element);
  }

  /**
   * @param argument
   * @param argumentName
   * @param elementName
   * @return a new {@link ArgumentDoesNotContainElementException} for the given
   *         argument, that has the given argumentName and does not contain an
   *         element with the given elementName
   */
  public static ArgumentDoesNotContainElementException forArgumentAndArgumentNameAndElementName(
    final Object argument,
    final String argumentName,
    final String elementName) {
    return //
    new ArgumentDoesNotContainElementException(argument, argumentName,
      new ErrorPredicateDto("does not contain a " + getElementNameFromElementName(elementName)));
  }

  /**
   * @param argument - Can be null
   * @param element  - Can be null
   * @return a new {@link ArgumentDoesNotContainElementException} for the given
   *         argument and element
   */
  public static ArgumentDoesNotContainElementException forArgumentAndElement(
    final Object argument,
    final Object element) {
    return new ArgumentDoesNotContainElementException(argument, element);
  }

  /**
   * @param elementName
   * @return the given elementName if the given elementName is not null and not
   *         blank, the default element name otherwise
   */
  private static String getElementNameFromElementName(final String elementName) {
    if (elementName != null && !elementName.isBlank()) {
      return elementName;
    }

    return DEFAULT_ELEMENT_NAME;
  }

  /**
   * @param element - Can be null
   * @return a name of the given element
   */
  private static String getNameOfElement(final Object element) {
    if (element != null) {
      return getNameOfElementWhenIsNotNull(element);
    }

    return DEFAULT_ELEMENT_NAME;
  }

  /**
   * @param element
   * @return a name of the given element for the case that the given element is
   *         not null
   */
  private static String getNameOfElementWhenIsNotNull(final Object element) {
    final var name = element.getClass().getSimpleName();

    if (name != null && !name.isEmpty()) {
      return name;
    }

    return DEFAULT_ELEMENT_NAME;
  }
}
