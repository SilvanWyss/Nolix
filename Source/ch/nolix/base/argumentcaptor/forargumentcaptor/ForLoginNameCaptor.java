/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.argumentcaptor.forargumentcaptor;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.argumentcaptor.forargumentcaptor.IForLoginNameCaptor;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <S> the type of the successor of a {@link ForLoginNameCaptor}
 */
public class ForLoginNameCaptor<S> extends AbstractArgumentCaptor<String, S> implements IForLoginNameCaptor<S> {
  /**
   * Creates a new {@link ForLoginNameCaptor}.
   */
  public ForLoginNameCaptor() {
  }

  /**
   * Creates a new {@link ForLoginNameCaptor} with the given nextArgumentCaptor.
   * 
   * @param nextArgumentCaptor
   */
  public ForLoginNameCaptor(final S nextArgumentCaptor) {
    super(nextArgumentCaptor);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final S forLoginName(final String loginName) {
    Validator.assertThat(loginName).thatIsNamed(LowerCaseVariableNameCatalog.LOGIN_NAME).isNotBlank();

    return setArgumentAndGetStoredSuccessor(loginName);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getLoginName() {
    return getStoredArgument();
  }
}
