/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.objectdata.entitytool;

import ch.nolix.systemapi.middata.model.EntityLoadingDto;
import ch.nolix.systemapi.objectdata.model.Entity;

/**
 * @author Silvan Wyss
 */
public interface IEntityFiller {
  /**
   * Fills up the given entity from the given entityLoadingDto.
   * 
   * @param entity
   * @param entityLoadingDto
   * @throws RuntimeException if the given entity is null or not of the required
   *                          entity type
   * @throws RuntimeException if the given entity is not valid
   * @throws RuntimeException if the given entityLoadingDto is not valid
   */
  void fillUpEntityFromEntityLoadingDto(Entity entity, EntityLoadingDto entityLoadingDto);
}
