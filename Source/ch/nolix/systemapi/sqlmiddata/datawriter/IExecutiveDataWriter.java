/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.systemapi.sqlmiddata.datawriter;

import ch.nolix.systemapi.middata.model.EntityCreationDto;
import ch.nolix.systemapi.middata.model.EntityDeletionDto;
import ch.nolix.systemapi.middata.model.EntityUpdateDto;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public interface IExecutiveDataWriter {
  /**
   * Adds a change to delete the given entity from the table with the given
   * tableName.
   * 
   * @param tableName
   * @param entity
   */
  void deleteEntity(String tableName, EntityDeletionDto entity);

  /**
   * Adds a change to delete the entries of the multi reference column with the
   * given multiReferenceColumnId of the entity with the given entityId.
   * 
   * @param entityId
   * @param multiReferenceColumnId
   */
  void deleteEntriesFromMultiReference(
    String entityId,
    String multiReferenceColumnId);

  /**
   * Adds a change to delete the entries of the multi value column with the given
   * multiValueColumnId of the entity with the given entityId.
   * 
   * @param entityId
   * @param multiValueColumnId
   */
  void deleteEntriesFromMultiValue(
    String entityId,
    String multiValueColumnId);

  /**
   * Adds a change to delete the entry, that references the entity with the given
   * referencedEntityId, from the multi reference column with the given
   * multiReferenceColumnId of the entity with the given entityId.
   * 
   * @param entityId
   * @param multiReferenceColumnId
   * @param referencedEntityId
   */
  void deleteEntryFromMultiReference(
    String entityId,
    String multiReferenceColumnId,
    String referencedEntityId);

  /**
   * Adds a change to delete the entry, that references back the entity with the
   * given backReferencedEntityId, from the multi back reference column with the
   * given multiBackReferenceColumnId of the entity with the given entityId.
   * 
   * @param entityId
   * @param multiBackReferenceColumnId
   * @param backReferencedEntityId
   */
  void deleteMultiBackReferenceEntry(
    String entityId,
    String multiBackReferenceColumnId,
    String backReferencedEntityId);

  /**
   * Adds a change to delete the given value from the multi value column with the
   * given multiValueColumnId of the entity with the given entityId.
   * 
   * @param entityId
   * @param multiValueColumnId
   * @param value
   */
  void deleteMultiValueEntry(String entityId, String multiValueColumnId, String value);

  /**
   * Adds an expectation that the database has the given schemaTimestamp.
   * 
   * @param schemaTimestamp
   */
  void expectGivenSchemaTimestamp(ITime schemaTimestamp);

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
   * @return true if the current {@link IExecutiveDataWriter} has changes, false
   *         otherwise
   */
  boolean hasChanges();

  /**
   * Adds a change to insert the given newEntity into the table with the given
   * tableName.
   * 
   * @param tableName
   * @param newEntity
   */
  void insertEntity(String tableName, EntityCreationDto newEntity);

  /**
   * Adds a change to insert an entry, that references back the entity with the
   * given backReferencedEntityId of the table with the given
   * backReferencedEntityTableId, into the multi back reference column with the
   * given multiBackReferenceColumnId of the entity with the given entityId.
   * 
   * @param entityId
   * @param multiBackReferenceColumnId
   * @param backReferencedEntityId
   * @param backReferencedEntityTableId
   */
  void insertEntryIntoMultiBackReference(
    String entityId,
    String multiBackReferenceColumnId,
    String backReferencedEntityId,
    String backReferencedEntityTableId);

  /**
   * Adds a change to insert the given entry into the multi value column with the
   * given multiValueColumnId of the entity with the given entityId.
   * 
   * @param entityId
   * @param multiValueColumnId
   * @param entry
   */
  void insertEntryIntoMultiValue(
    String entityId,
    String multiValueColumnId,
    String entry);

  /**
   * Adds a change to insert an entry, that references the entity with the given
   * referencedEntityId of the table with the given referencedEntityTableId, into
   * the multi reference column with the given multiReferenceColumnId of the
   * entity with the given entityId.
   * 
   * @param entityId
   * @param multiReferenceColumnId
   * @param referencedEntityId
   * @param referencedEntityTableId
   */
  void insertMultiReferenceEntry(
    String entityId,
    String multiReferenceColumnId,
    String referencedEntityId,
    String referencedEntityTableId);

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
   * Adds a change to apply the given entityUpdate on the table with the given
   * tableName.
   * 
   * @param tableName
   * @param entityUpdate
   */
  void updateEntityOnTable(String tableName, EntityUpdateDto entityUpdate);
}
