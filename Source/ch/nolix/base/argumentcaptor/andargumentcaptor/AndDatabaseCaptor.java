/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.argumentcaptor.andargumentcaptor;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.argumentcaptor.andargumentcaptor.IAndDatabaseCaptor;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <S> the type of the successor of a {@link AndDatabaseCaptor}
 */
public class AndDatabaseCaptor<S> extends AbstractArgumentCaptor<String, S> implements IAndDatabaseCaptor<S> {
  /**
   * Creates a new {@link AndDatabaseCaptor}.
   */
  public AndDatabaseCaptor() {
  }

  /**
   * Creates a new {@link AndDatabaseCaptor} with the given nextArgumentCaptor.
   * 
   * @param nextArgumentCaptor
   */
  public AndDatabaseCaptor(final S nextArgumentCaptor) {
    super(nextArgumentCaptor);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final S andDatabase(final String database) {
    Validator.assertThat(database).thatIsNamed(LowerCaseVariableNameCatalog.DATABASE).isNotBlank();

    return setArgumentAndGetStoredSuccessor(database);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getDatabase() {
    return getStoredArgument();
  }
}
