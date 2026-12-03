/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.argumentcaptor.forargumentcaptor;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.argumentcaptor.forargumentcaptor.IForPasswordCaptor;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <S> the type of the successor of a {@link ForPasswordCaptor}
 */
public class ForPasswordCaptor<S> extends AbstractArgumentCaptor<String, S> implements IForPasswordCaptor<S> {
  /**
   * Creates a new {@link ForPasswordCaptor}.
   */
  public ForPasswordCaptor() {
  }

  /**
   * Creates a new {@link ForPasswordCaptor} with the given nextArgumentCaptor.
   * 
   * @param nextArgumentCaptor
   */
  public ForPasswordCaptor(final S nextArgumentCaptor) {
    super(nextArgumentCaptor);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final S forPassword(final String password) {
    Validator.assertThat(password).thatIsNamed(LowerCaseVariableNameCatalog.PASSWORD).isNotBlank();

    return setArgumentAndGetStoredSuccessor(password);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getPassword() {
    return getStoredArgument();
  }
}
