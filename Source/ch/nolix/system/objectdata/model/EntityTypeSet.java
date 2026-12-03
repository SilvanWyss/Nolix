/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.PluralLowerCaseVariableNameCatalog;
import ch.nolix.systemapi.objectdata.model.Entity;
import ch.nolix.systemapi.objectdata.model.IEntityTypeSet;

/**
 * @author Silvan Wyss
 */
public final class EntityTypeSet implements IEntityTypeSet {
  public static final EntityTypeSet EMPTY_SCHEMA = new EntityTypeSet(ImmutableList.createEmpty());

  private final ImmutableList<Class<? extends Entity>> entityTypes;

  /**
   * Creates a new {@link EntityTypeSet} with the given entityTypes.
   * 
   * @param entityTypes
   */
  private EntityTypeSet(final ExtendedIterable<Class<? extends Entity>> entityTypes) {
    Validator.assertThat(entityTypes)
      .thatIsNamed(PluralLowerCaseVariableNameCatalog.ENTITY_TYPES)
      .containsDistinctNonNullElementsOnly();

    this.entityTypes = ImmutableList.fromIterable(entityTypes);
  }

  /**
   * @param entityType
   * @param entityTypes
   * @return a new {@link EntityTypeSet} with the given entityType and entityTypes
   * @throws RuntimeException if the given entityType is null
   * @throws RuntimeException if the given entityTypes is null
   * @throws RuntimeException if one of the given entityTypes is null
   * @throws RuntimeException if the given entityType and entityTypes are not
   *                          distinct
   */
  @SuppressWarnings("unchecked")
  public static EntityTypeSet withEntityType(
    final Class<?> entityType,
    final Class<?>... entityTypes) {
    final ILinkedList<Class<? extends Entity>> allEntityTypes = LinkedList.createEmpty();

    allEntityTypes.addAtEnd((Class<Entity>) entityType);

    for (final var t : entityTypes) {
      allEntityTypes.addAtEnd((Class<Entity>) t);
    }

    return new EntityTypeSet(allEntityTypes);
  }

  /**
   * @param entityTypes
   * @return a new {@link EntityTypeSet} with the given entityTypes
   * @throws RuntimeException if the given entityTypes is null
   * @throws RuntimeException if one of the given entityTypes is null
   * @throws RuntimeException if the given entityTypes are not distinct
   */
  public static EntityTypeSet withEntityTypes(final ExtendedIterable<Class<? extends Entity>> entityTypes) {
    return new EntityTypeSet(entityTypes);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<Class<? extends Entity>> getEntityTypes() {
    return entityTypes;
  }
}
