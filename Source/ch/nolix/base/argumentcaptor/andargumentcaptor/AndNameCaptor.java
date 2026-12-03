/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.argumentcaptor.andargumentcaptor;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.argumentcaptor.andargumentcaptor.IAndNameCaptor;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <S> the type of the successor of a {@link AndNameCaptor}
 */
public class AndNameCaptor<S> extends AbstractArgumentCaptor<String, S> implements IAndNameCaptor<S> {
  /**
   * Creates a new {@link AndNameCaptor}.
   */
  public AndNameCaptor() {
  }

  /**
   * Creates a new {@link AndNameCaptor} with the given nextArgumentCaptor.
   * 
   * @param nextArgumentCaptor
   */
  public AndNameCaptor(final S nextArgumentCaptor) {
    super(nextArgumentCaptor);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final S andName(final String name) {
    Validator.assertThat(name).thatIsNamed(LowerCaseVariableNameCatalog.NAME).isNotBlank();

    return setArgumentAndGetStoredSuccessor(name);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getName() {
    return getStoredArgument();
  }
}
