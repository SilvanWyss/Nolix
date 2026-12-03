/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.objectdata.model.BaseReference;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.Field;

/**
 * @author Silvan Wyss
 * @param <E> the type of the {@link Entity}s of a
 *            {@link AbstractBaseReference}.
 */
public abstract class AbstractBaseReference<E extends Entity> extends AbstractField implements BaseReference {
  private final ImmutableList<String> referenceableTableNames;

  /**
   * Creates a new {@link AbstractBaseReference} with the given
   * referenceableTableNames.
   * 
   * @param referenceableTableNames
   */
  protected AbstractBaseReference(final ExtendedIterable<String> referenceableTableNames) {
    Validator.assertThatTheStrings(referenceableTableNames).areNotBlank();
    this.referenceableTableNames = ImmutableList.fromIterable(referenceableTableNames);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<String> getReferenceableTableNames() {
    return referenceableTableNames;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final ExtendedIterable<BaseReference> getStoredBackReferencedBaseReferences() {
    return ImmutableList.createEmpty();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean referencesBackEntity(final Entity entity) {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean referencesBackEntityWithId(final String id) {
    return false;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean referencesBackField(final Field field) {
    return false;
  }

  /**
   * Updates the probable back reference of the given entity that references back
   * the current {@link AbstractBaseReference}.
   * 
   * @param entity
   */
  protected final void updateProbableBackReferenceForSetOrAddedEntity(final E entity) {
    for (final var p : entity.getStoredFields()) {
      switch (p.getType()) {
        case BACK_REFERENCE:
          final var backReference = (BackReference<?>) p;

          if (backReference.referencesBackField(this)) {
            backReference.setBackReferencedEntityOnly(getStoredParentEntity());
          }

          break;
        case OPTIONAL_BACK_REFERENCE:
          final var optionalBackReference = (OptionalBackReference<?>) p;

          if (optionalBackReference.referencesBackField(this)) {
            optionalBackReference.setBackReferencedEntityOnly(getStoredParentEntity());
          }

          break;
        default:
          // Does nothing.
      }
    }
  }
}
