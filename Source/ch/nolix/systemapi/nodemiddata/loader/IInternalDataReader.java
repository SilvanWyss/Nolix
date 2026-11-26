/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.nodemiddata.loader;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.middata.model.EntityLoadingDto;
import ch.nolix.systemapi.middata.model.MultiBackReferenceEntryDto;
import ch.nolix.systemapi.middata.model.MultiReferenceEntryDto;
import ch.nolix.systemapi.midschemainfo.model.ColumnInfoDto;
import ch.nolix.systemapi.midschemainfo.model.TableInfoDto;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public interface IInternalDataReader {
  /**
   * @return the name of the database of the current {@link IInternalDataReader}
   */
  String getDatabaseName();

  /**
   * @param tableName
   * @return the number of entities of the table with the given tableName
   */
  int getEntityCount(String tableName);

  /**
   * @return the schema timestamp of the database of the current
   *         {@link IInternalDataReader}
   */
  ITime getSchemaTimestamp();

  /**
   * @param tableView
   * @return the entities of the table of the given tableView
   */
  ExtendedIterable<EntityLoadingDto> loadEntitiesOfTable(TableInfoDto tableView);

  /**
   * @param tableView
   * @param id
   * @return the entity with the given id of the table of the given tableView
   * @throws RuntimeException if the table of the given tableView does not contain
   *                          an entity with the given id
   */
  EntityLoadingDto loadEntity(TableInfoDto tableView, String id);

  /**
   * @param tableName
   * @param entityId
   * @param multiBackReferenceColumnView
   * @return the ids of the entities the multi back reference of the given
   *         multiBackReferenceColumnView of the entity with the given entityId of
   *         the table with the given tableName references back
   */
  ExtendedIterable<String> loadMultiBackReferenceBackReferencedEntityIds(
    String tableName,
    String entityId,
    ColumnInfoDto multiBackReferenceColumnView);

  /**
   * @param tableName
   * @param entityId
   * @param multiBackReferenceColumn
   * @return the entries of the multi back reference of the given
   *         multiBackReferenceColumn of the entity with the given entityId of the
   *         table with the given tableName
   */
  ExtendedIterable<MultiBackReferenceEntryDto> loadMultiBackReferenceEntries(
    String tableName,
    String entityId,
    ColumnInfoDto multiBackReferenceColumn);

  /**
   * @param tableName
   * @param entityId
   * @param multiReferenceColumnView
   * @return the entries of the multi reference of the given
   *         multiReferenceColumnView of the entity with the given entityId of the
   *         table with the given tableName
   */
  ExtendedIterable<MultiReferenceEntryDto> loadMultiReferenceEntries(
    String tableName,
    String entityId,
    ColumnInfoDto multiReferenceColumnView);

  /**
   * @param tableName
   * @param entityId
   * @param multiValueColumnView
   * @return the entries of the multi value of the given multiValueColumnView of
   *         the entity with the given entityId of the table with the given
   *         tableName
   */
  ExtendedIterable<Object> loadMultiValueEntries(
    String tableName,
    String entityId,
    ColumnInfoDto multiValueColumnView);

  /**
   * @param tableName
   * @param id
   * @return true if the table with the given tableName contains an entity with
   *         the given id, false otherwise
   */
  boolean tableContainsEntityWithGivenId(String tableName, String id);

  /**
   * @param tableName
   * @param columnView
   * @param value
   * @return true if the table with the given tableName contains an entity with
   *         the given value at the column of the given columnView, false
   *         otherwise
   */
  boolean tableContainsEntityWithGivenValueAtGivenColumn(
    String tableName,
    ColumnInfoDto columnView,
    String value);

  /**
   * @param tableName
   * @param columnView
   * @param value
   * @param entitiesToIgnoreIds
   * @return true if the table with the given tableName contains an entity, that
   *         does not have one of the given entitiesToIgnoreIds, with the given
   *         value at the column of the given columnView, false otherwise
   */
  boolean tableContainsEntityWithGivenValueAtGivenColumnIgnoringGivenEntities(
    String tableName,
    ColumnInfoDto columnView,
    String value,
    ExtendedIterable<String> entitiesToIgnoreIds);
}
