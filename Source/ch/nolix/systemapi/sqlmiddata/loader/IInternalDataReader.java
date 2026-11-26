/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.sqlmiddata.loader;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.systemapi.middata.model.MultiBackReferenceEntryDto;
import ch.nolix.systemapi.middata.model.MultiReferenceEntryDto;
import ch.nolix.systemapi.midschema.structure.TableIdentification;
import ch.nolix.systemapi.midschemainfo.model.ColumnInfoDto;
import ch.nolix.systemapi.midschemainfo.model.DatabaseInfoDto;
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
   * @param table
   * @param entityId
   * @param multiBackReferenceColumnId
   * @return the entries of the multi back reference column with the given
   *         multiBackReferenceColumnId of the entity with the given entityId of
   *         the given table
   */
  ExtendedIterable<MultiBackReferenceEntryDto> loadMultiBackReferenceEntries(
    TableIdentification table,
    String entityId,
    String multiBackReferenceColumnId);

  /**
   * @param entityId
   * @param multiBackReferenceColumnId
   * @return the ids of the entries of the multi back reference column with the
   *         given multiBackReferenceColumnId of the entity with the given
   *         entityId
   */
  ExtendedIterable<String> loadMultiBackReferenceEntriesIds(
    String entityId,
    String multiBackReferenceColumnId);

  /**
   * @param entityId
   * @param multiReferenceColumnId
   * @param databaseView
   * @return the entries of the multi reference column with the given
   *         multiReferenceColumnId of the entity with the given entityId
   */
  ExtendedIterable<MultiReferenceEntryDto> loadMultiReferenceEntries(
    String entityId,
    String multiReferenceColumnId,
    DatabaseInfoDto databaseView);

  /**
   * @param entityId
   * @param multiValueColumnView
   * @return the entries of the multi value column of the given
   *         multiValueColumnView of the entity with the given entityId
   */
  ExtendedIterable<Object> loadMultiValueEntries(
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
