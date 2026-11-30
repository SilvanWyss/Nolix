/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectdata.model;

import ch.nolix.systemapi.middata.model.EntityLoadingDto;
import ch.nolix.systemapi.objectdata.entitytool.IEntityFiller;
import ch.nolix.systemapi.objectdata.model.Entity;

/**
 * @author Silvan Wyss
 */
public final class EntityFiller implements IEntityFiller {
  private static final EntityContentFieldsFiller ENTITY_CONTENT_FIELDS_FILLER = new EntityContentFieldsFiller();

  /**
   * {@inheritDoc}
   */
  @Override
  public void fillUpEntityFromEntityLoadingDto(
    final Entity entity,
    final EntityLoadingDto entityLoadingDto) {
    final var id = entityLoadingDto.id();
    final var saveStamp = entityLoadingDto.saveStamp();
    final var contentFields = entityLoadingDto.contentFields();
    final var baseEntity = (AbstractBaseEntity) entity;

    baseEntity.setLoadedAndIdAndSaveStamp(id, saveStamp);

    ENTITY_CONTENT_FIELDS_FILLER.fillUpEntityContentFieldsFromContentFieldDtos(entity, contentFields);
  }
}
