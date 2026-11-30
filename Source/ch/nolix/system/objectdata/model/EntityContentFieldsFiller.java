/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.middata.model.EntityLoadingDto;
import ch.nolix.systemapi.middata.model.FieldDto;
import ch.nolix.systemapi.objectdata.entitytool.IEntityContentFieldsFiller;
import ch.nolix.systemapi.objectdata.model.Entity;

/**
 * @author Silvan Wyss
 */
public final class EntityContentFieldsFiller implements IEntityContentFieldsFiller {
  /**
   * {@inheritDoc}
   */
  @Override
  public void fillUpEntityContentFieldsFromContentFieldDtos(
    final Entity entity,
    final ExtendedIterable<FieldDto> contentFieldDtos) {
    final var localEntity = (AbstractBaseEntity) entity;
    final var entityFields = localEntity.getStoredFields();

    for (final var f : contentFieldDtos) {
      final var entityField = entityFields.getStoredFirst(f2 -> f2.hasName(f.columnName()));

      entityField.setNullableValue(f.nullableValue(), f.nullableAdditionalValue());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void fillUpEntityContentFieldsFromEntityLoadingDto(
    final Entity entity,
    final EntityLoadingDto entityLoadingDto) {
    final var contentFields = entityLoadingDto.contentFields();

    fillUpEntityContentFieldsFromContentFieldDtos(entity, contentFields);
  }
}
