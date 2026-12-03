/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.objectdata.model.BaseBackReference;
import ch.nolix.systemapi.objectdata.model.Entity;

/**
 * @author Silvan Wyss
 */
public abstract class AbstractBaseBackReference extends AbstractField implements BaseBackReference {
  private final ImmutableList<String> backReferenceableTableNames;

  private final String backReferencedFieldName;

  /**
   * Creates a new {@link AbstractBaseBackReference} with the given
   * backReferenceableTableNames and backReferencedFieldName.
   * 
   * @param backReferenceableTableNames
   * @param backReferencedFieldName
   */
  protected AbstractBaseBackReference(
    final ExtendedIterable<String> backReferenceableTableNames,
    final String backReferencedFieldName) {

    Validator.assertThatTheStrings(backReferenceableTableNames).areNotBlank();

    Validator
      .assertThat(backReferencedFieldName)
      .thatIsNamed("back referenced field name")
      .isNotBlank();

    this.backReferenceableTableNames = ImmutableList.fromIterable(backReferenceableTableNames);
    this.backReferencedFieldName = backReferencedFieldName;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<String> getBackReferenceableTableNames() {
    return backReferenceableTableNames;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final String getBackReferencedFieldName() {
    return backReferencedFieldName;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<BaseBackReference> getStoredBaseBackReferencesWhoReferencesBackThis() {
    return ImmutableList.createEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean referencesEntity(final Entity entity) {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean referencesUninsertedEntity() {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected final void noteInsertIntoDatabase() {
    // Does nothing.
  }
}
