/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.objectdata.model;

import ch.nolix.baseapi.attribute.mandatoryattribute.IdHolder;
import ch.nolix.baseapi.attribute.optionalattribute.OptionalSaveStampHolder;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.objectcomposition.datamodelcomponent.DatabaseComponent;
import ch.nolix.baseapi.objectcomposition.datamodelcomponent.TableComponent;
import ch.nolix.systemapi.database.databaseobject.DatabaseObject;
import ch.nolix.systemapi.database.databaseobject.Deletable;

/**
 * @author Silvan Wyss
 */
public interface Entity
extends
Deletable,
DatabaseComponent<IDatabase>,
DatabaseObject,
IdHolder,
OptionalSaveStampHolder,
TableComponent<ITable<? extends Entity>> {
  /**
   * @return the name of the parent {@link ITable} of the current {@link Entity}
   * @throws RuntimeException if the current {@link Entity} does not belong to a
   *                          {@link ITable}
   */
  String getParentTableName();

  /**
   * @return a short description of the current {@link Entity}
   */
  String getShortDescription();

  /**
   * @return the fields of the current {@link Entity}
   */
  ExtendedIterable<? extends Field> getStoredFields();

  /**
   * @return true if the current {@link Entity} is referenced in the persisted
   *         data, false otherwise
   */
  boolean isReferencedInPersistedData();

  /**
   * @param entitiesToIgnoreIds
   * @return true if the current {@link Entity} is referenced in the persisted
   *         data, ignoring the {@link Entity}s with the given
   *         entitiesToIgnoreIds, false otherwise
   */
  boolean isReferencedInPersistedDataIgnoringGivenEntities(ExtendedIterable<String> entitiesToIgnoreIds);
}
