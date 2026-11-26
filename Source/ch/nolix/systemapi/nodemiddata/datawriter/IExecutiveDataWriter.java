/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.nodemiddata.datawriter;

import ch.nolix.baseapi.document.node.Node;
import ch.nolix.systemapi.middata.model.EntityUpdateDto;
import ch.nolix.systemapi.midschemainfo.model.TableInfoDto;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public interface IExecutiveDataWriter {
  /**
   * Adds a change to clear the multi reference at the given
   * multiReferencedColumnOneBasedOrdinalIndex of the entity with the given
   * entityId of the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param multiReferencedColumnOneBasedOrdinalIndex
   */
  void clearMultiReference(
    String tableName,
    String entityId,
    int multiReferencedColumnOneBasedOrdinalIndex);

  /**
   * Adds a change to clear the multi value at the given
   * multiValueColumnOneBasedOrdinalIndex of the entity with the given entityId of
   * the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param multiValueColumnOneBasedOrdinalIndex
   */
  void clearMultiValue(
    String tableName,
    String entityId,
    int multiValueColumnOneBasedOrdinalIndex);

  /**
   * Adds a change to delete the entity with the given entityId and
   * entitySaveStamp of the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param entitySaveStamp
   */
  void deleteEntity(
    String tableName,
    String entityId,
    String entitySaveStamp);

  /**
   * Adds a change to delete the entry with the given backReferencedEntityId from
   * the multi back reference at the given
   * multiBackReferenceColumnOneBasedOrdinalIndex of the entity with the given
   * entityId of the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param multiBackReferenceColumnOneBasedOrdinalIndex
   * @param backReferencedEntityId
   */
  void deleteMultiBackReferenceEntry(
    String tableName,
    String entityId,
    int multiBackReferenceColumnOneBasedOrdinalIndex,
    String backReferencedEntityId);

  /**
   * Adds a change to delete the entry with the given referencedEntityId from the
   * multi reference at the given multiReferencedColumnOneBasedOrdinalIndex of the
   * entity with the given entityId of the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param multiReferencedColumnOneBasedOrdinalIndex
   * @param referencedEntityId
   */
  void deleteMultiReferenceEntry(
    String tableName,
    String entityId,
    int multiReferencedColumnOneBasedOrdinalIndex,
    String referencedEntityId);

  /**
   * Adds a change to delete the given entry from the multi value at the given
   * multiValueColumnOneBasedOrdinalIndex of the entity with the given entityId of
   * the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param multiValueColumnOneBasedOrdinalIndex
   * @param entry
   */
  void deleteMultiValueEntry(
    String tableName,
    String entityId,
    int multiValueColumnOneBasedOrdinalIndex,
    String entry);

  /**
   * Adds an expectation that the database has the given schemaTimestamp.
   * 
   * @param schemaTimestamp
   */
  void expectSchemaTimestamp(ITime schemaTimestamp);

  /**
   * Adds an expectation that the table with the given tableName contains the
   * entity with the given entityId.
   * 
   * @param tableName
   * @param entityId
   */
  void expectTableContainsEntity(String tableName, String entityId);

  /**
   * @return the number of saves of the current {@link IExecutiveDataWriter}
   */
  int getSaveCount();

  /**
   * @return true if the current {@link IExecutiveDataWriter} has updates, false
   *         otherwise
   */
  boolean hasUpdates();

  /**
   * Adds a change to insert the given entityNode into the table with the given
   * tableName and the given entityIndexNode for the entity with the given
   * entityId.
   * 
   * @param tableName
   * @param entityId
   * @param entityIndexNode
   * @param entityNode
   */
  void insertEntity(
    String tableName,
    String entityId,
    Node<?> entityIndexNode,
    Node<?> entityNode);

  /**
   * Adds a change to insert the given multiBackReferenceEntryNode into the multi
   * back reference at the given multiBackReferenceColumnOneBasedOrdinalIndex of
   * the entity with the given entityId of the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param multiBackReferenceColumnOneBasedOrdinalIndex
   * @param multiBackReferenceEntryNode
   */
  void insertMultiBackReferenceEntry(
    String tableName,
    String entityId,
    int multiBackReferenceColumnOneBasedOrdinalIndex,
    Node<?> multiBackReferenceEntryNode);

  /**
   * Adds a change to insert the given multiReferenceEntryNode into the multi
   * reference at the given multiReferenceColumnOneBasedOrdinalIndex of the entity
   * with the given entityId of the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param multiReferenceColumnOneBasedOrdinalIndex
   * @param multiReferenceEntryNode
   */
  void insertMultiReferenceEntry(
    String tableName,
    String entityId,
    int multiReferenceColumnOneBasedOrdinalIndex,
    Node<?> multiReferenceEntryNode);

  /**
   * Adds a change to insert the given value into the multi value at the given
   * multiValueColumnOneBasedOrdinalIndex of the entity with the given entityId of
   * the table with the given tableName.
   * 
   * @param tableName
   * @param entityId
   * @param multiValueColumnOneBasedOrdinalIndex
   * @param value
   */
  void insertMultiValueEntry(
    String tableName,
    String entityId,
    int multiValueColumnOneBasedOrdinalIndex,
    String value);

  /**
   * Removes all changes and expectations of the current
   * {@link IExecutiveDataWriter}.
   */
  void reset();

  /**
   * Saves the changes of the current {@link IExecutiveDataWriter} and resets the
   * current {@link IExecutiveDataWriter}.
   */
  void saveChangesAndReset();

  /**
   * Adds a change to apply the given entityUpdate using the given tableView.
   * 
   * @param entityUpdate
   * @param tableView
   */
  void updateEntity(EntityUpdateDto entityUpdate, TableInfoDto tableView);
}
