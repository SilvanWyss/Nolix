/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.argumentcaptor.andargumentcaptor;

import ch.nolix.base.argumentcaptor.base.AbstractArgumentCaptor;
import ch.nolix.baseapi.argumentcaptor.andargumentcaptor.IAndSchemaCaptor;

/**
 * @author Silvan Wyss
 * @param <T> the type of the schema of a {@link AndSchemaCaptor}
 * @param <S> the type of the successor of a {@link AndSchemaCaptor}
 */
public class AndSchemaCaptor<T, S> extends AbstractArgumentCaptor<T, S> implements IAndSchemaCaptor<T, S> {
  /**
   * Creates a new {@link AndSchemaCaptor}.
   */
  public AndSchemaCaptor() {
  }

  /**
   * Creates a new {@link AndSchemaCaptor} with the given nextArgumentCaptor.
   * 
   * @param nextArgumentCaptor
   */
  public AndSchemaCaptor(final S nextArgumentCaptor) {
    super(nextArgumentCaptor);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final S andSchema(final T schema) {
    return setArgumentAndGetStoredSuccessor(schema);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final T getStoredSchema() {
    return getStoredArgument();
  }
}
