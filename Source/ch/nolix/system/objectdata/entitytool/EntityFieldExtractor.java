/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.entitytool;

import ch.nolix.base.datastructure.immutablelist.ImmutableList;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.systemapi.objectdata.entitytool.IEntityFieldExtractor;
import ch.nolix.systemapi.objectdata.model.Field;

/**
 * @author Silvan Wyss
 */
public final class EntityFieldExtractor implements IEntityFieldExtractor {
  /**
   * @param entity
   * @param fieldClass
   * @param <F>        the type of the fields to extract
   * @return the fields of the given fieldClass of the given entity for the case
   *         that the given entity is not null
   */
  private static <F extends Field> ExtendedIterable<F> extractStoredFieldsFromEntityWhenEntityIsNotNull(
    final Object entity,
    final Class<F> fieldClass) {
    final ILinkedList<F> fields = LinkedList.createEmpty();

    fillUpFieldsFromEntityIntoList(entity, fieldClass, fields);

    return fields;
  }

  /**
   * Adds the fields of the given fieldClass of the given entity to the given
   * list.
   * 
   * @param entity
   * @param fieldClass
   * @param list
   * @param <F>        the type of the fields to add
   */
  private static <F extends Field> void fillUpFieldsFromEntityIntoList(
    final Object entity,
    final Class<F> fieldClass,
    final ILinkedList<F> list) {
    Class<?> entityClass = entity.getClass();

    while (entityClass != null) {
      fillUpFieldsFromEntityAndEntityClassIntoList(entity, entityClass, fieldClass, list);

      entityClass = entityClass.getSuperclass();
    }
  }

  /**
   * Adds the fields of the given fieldClass of the given entity that are declared
   * in the given entityClass to the given list.
   * 
   * @param entity
   * @param entityClass
   * @param fieldClass
   * @param list
   * @param <F>         the type of the fields to add
   */
  private static <F extends Field> void fillUpFieldsFromEntityAndEntityClassIntoList(
    final Object entity,
    final Class<?> entityClass,
    final Class<F> fieldClass,
    final ILinkedList<F> list) {
    for (final var f : entityClass.getDeclaredFields()) {
      if (isField(f, fieldClass)) {
        fillUpFieldFromEntityAndJavaFieldIntoList(entity, f, list);
      }
    }
  }

  /**
   * @param javaField
   * @param fieldClass
   * @param <F>        the type of the given fieldClass
   * @return true if the given javaField can store a field of the given
   *         fieldClass, false otherwise
   */
  private static <F extends Field> boolean isField(final java.lang.reflect.Field javaField, final Class<F> fieldClass) {
    return ReflectionTool.canStoreValueOfTypeOrSuperType(javaField, fieldClass);
  }

  /**
   * Adds the field the given javaField stores in the given entity to the given
   * list.
   * 
   * @param entity
   * @param javaField
   * @param list
   * @param <F>       the type of the field to add
   * @throws RuntimeException if the given javaField cannot be accessed
   */
  private static <F extends Field> void fillUpFieldFromEntityAndJavaFieldIntoList(
    final Object entity,
    final java.lang.reflect.Field javaField,
    final ILinkedList<F> list) {
    javaField.setAccessible(true);

    try {
      @SuppressWarnings("unchecked")
      final var field = (F) javaField.get(entity);

      list.addAtEnd(field);
    } catch (final IllegalAccessException illegalAccessException) {
      throw WrapperException.forError(illegalAccessException);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public <F extends Field> ExtendedIterable<F> extractStoredFieldsFromEntity(
    final Object entity,
    final Class<F> fieldClass) {
    if (entity == null) {
      return ImmutableList.createEmpty();
    }

    return extractStoredFieldsFromEntityWhenEntityIsNotNull(entity, fieldClass);
  }
}
