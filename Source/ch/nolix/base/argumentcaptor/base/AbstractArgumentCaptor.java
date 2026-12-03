/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.argumentcaptor.base;

import java.util.function.Supplier;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.argumentcaptor.base.ArgumentCaptor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentDoesNotHaveAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentHasAttributeException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <A> the type of the argument of a {@link AbstractArgumentCaptor}
 * @param <S> the type of the successor of a {@link AbstractArgumentCaptor}
 */
public abstract class AbstractArgumentCaptor<A, S> implements ArgumentCaptor<S> {
  private boolean hasArgument;

  private A optionalArgument;

  private final AbstractArgumentCaptor<?, ?> successorArgumentCaptor;

  private final S successorArgumentCaptorAsSuccessor;

  private Supplier<S> optionalBuilder;

  /**
   * Creates a new {@link AbstractArgumentCaptor}.
   */
  protected AbstractArgumentCaptor() {
    successorArgumentCaptor = null;
    successorArgumentCaptorAsSuccessor = null;
  }

  /**
   * Creates a new {@link AbstractArgumentCaptor} with the given
   * successorArgumentCaptor.
   * 
   * @param successorArgumentCaptor
   */
  protected AbstractArgumentCaptor(final S successorArgumentCaptor) {
    if (successorArgumentCaptor instanceof final AbstractArgumentCaptor<?, ?> argumentCaptor) {
      this.successorArgumentCaptor = argumentCaptor;
      this.successorArgumentCaptorAsSuccessor = successorArgumentCaptor;
    } else {
      throw InvalidArgumentException.forArgumentAndArgumentName(successorArgumentCaptor, "successor argument captor");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final S suArCa() {
    assertHasNextArgumentCaptor();

    return successorArgumentCaptorAsSuccessor;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected final void finalize() throws Throwable {
    // Does nothing.
  }

  /**
   * @return the argument the current {@link AbstractArgumentCaptor} has
   *         captured
   * @throws RuntimeException if the current {@link AbstractArgumentCaptor} has
   *                          not captured an argument
   */
  protected final A getStoredArgument() {
    assertHasArgument();

    return optionalArgument;
  }

  /**
   * Sets the given argument to the current {@link AbstractArgumentCaptor}.
   * 
   * @param argument
   * @return the successor of the current {@link AbstractArgumentCaptor}
   */
  protected final S setArgumentAndGetStoredSuccessor(final A argument) {
    setArgument(argument);

    return getNext();
  }

  /**
   * Sets the given builder to the last {@link AbstractArgumentCaptor} of the
   * chain of the current {@link AbstractArgumentCaptor}.
   * 
   * @param builder
   * @throws RuntimeException if the given builder is null
   * @throws RuntimeException if the last {@link AbstractArgumentCaptor} of the
   *                          chain of the current
   *                          {@link AbstractArgumentCaptor} has already a
   *                          builder
   */
  @SuppressWarnings("unchecked")
  protected final void setBuilder(final Supplier<?> builder) {
    if (hasNextArgumentCaptor()) {
      successorArgumentCaptor.setBuilder(builder);
    } else {
      assertDoesNotHaveBuilder();
      Validator.assertThat(builder).thatIsNamed(LowerCaseVariableNameCatalog.BUILDER).isNotNull();

      this.optionalBuilder = (Supplier<S>) builder;
    }
  }

  /**
   * @throws RuntimeException if the current {@link AbstractArgumentCaptor} has
   *                          a builder
   */
  private void assertDoesNotHaveBuilder() {
    if (hasBuilder()) {
      throw ArgumentHasAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.BUILDER);
    }
  }

  /**
   * @throws RuntimeException if the current {@link AbstractArgumentCaptor} does
   *                          not have an argument
   */
  private void assertHasArgument() {
    if (!hasArgument()) {
      throw //
      ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.ARGUMENT);
    }
  }

  /**
   * @throws RuntimeException if the current {@link AbstractArgumentCaptor} does
   *                          not have a builder
   */
  private void assertHasBuilder() {
    if (!hasBuilder()) {
      throw //
      ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, LowerCaseVariableNameCatalog.BUILDER);
    }
  }

  /**
   * @throws RuntimeException if the current {@link AbstractArgumentCaptor} does
   *                          not have a next argument captor
   */
  private void assertHasNextArgumentCaptor() {
    if (!hasNextArgumentCaptor()) {
      throw ArgumentDoesNotHaveAttributeException.forArgumentAndAttributeName(this, "next argument captor");
    }
  }

  /**
   * @return the result of the builder of the current
   *         {@link AbstractArgumentCaptor}
   * @throws RuntimeException if the current {@link AbstractArgumentCaptor} does
   *                          not have a builder
   */
  private S build() {
    return getStoredBuilder().get();
  }

  /**
   * @return the next argument captor of the current
   *         {@link AbstractArgumentCaptor} if it has one, the result of its
   *         builder otherwise
   */
  private S getNext() {
    if (hasNextArgumentCaptor()) {
      return successorArgumentCaptorAsSuccessor;
    }

    return build();
  }

  /**
   * @return the builder of the current {@link AbstractArgumentCaptor}
   * @throws RuntimeException if the current {@link AbstractArgumentCaptor} does
   *                          not have a builder
   */
  private Supplier<S> getStoredBuilder() {
    assertHasBuilder();

    return optionalBuilder;
  }

  /**
   * @return true if the current {@link AbstractArgumentCaptor} has an argument,
   *         false otherwise
   */
  private boolean hasArgument() {
    return hasArgument;
  }

  /**
   * @return true if the current {@link AbstractArgumentCaptor} has a builder,
   *         false otherwise
   */
  private boolean hasBuilder() {
    return optionalBuilder != null;
  }

  /**
   * @return true if the current {@link AbstractArgumentCaptor} has a next
   *         argument captor, false otherwise
   */
  private boolean hasNextArgumentCaptor() {
    return successorArgumentCaptor != null;
  }

  /**
   * Sets the given argument to the current {@link AbstractArgumentCaptor}.
   * 
   * @param argument
   */
  private void setArgument(final A argument) {
    hasArgument = true;

    this.optionalArgument = argument;
  }
}
