/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.nodemiddata.datawriter;

import java.util.function.Consumer;

import ch.nolix.base.document.node.MutableNode;
import ch.nolix.base.programcontrol.updater.Updater;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.document.node.IMutableNode;
import ch.nolix.baseapi.document.node.Node;
import ch.nolix.baseapi.programcontrol.updater.IUpdater;
import ch.nolix.systemapi.middata.model.EntityUpdateDto;
import ch.nolix.systemapi.midschemainfo.model.TableInfoDto;
import ch.nolix.systemapi.nodemiddata.datawriter.IExecutiveDataWriter;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public final class ExecutiveDataWriter implements IExecutiveDataWriter {
  private final IMutableNode<?> nodeDatabase;

  private final IUpdater<IMutableNode<?>> updater = new Updater<>();

  private int saveCount;

  /**
   * Creates a new {@link ExecutiveDataWriter} with the given nodeDatabase.
   * 
   * @param nodeDatabase
   */
  private ExecutiveDataWriter(final IMutableNode<?> nodeDatabase) {
    Validator.assertThat(nodeDatabase).thatIsNamed("node database").isNotNull();

    this.nodeDatabase = nodeDatabase;
  }

  /**
   * @param nodeDatabase
   * @return a new {@link ExecutiveDataWriter} for the given nodeDatabase
   */
  public static ExecutiveDataWriter forNodeDatabase(final IMutableNode<?> nodeDatabase) {
    return new ExecutiveDataWriter(nodeDatabase);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clearMultiReference(
    final String tableName,
    final String entityId,
    final int multiReferencedColumnOneBasedOrdinalIndex) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> //
    DataWriterActionProvider.clearMultiReference(d, tableName, entityId, multiReferencedColumnOneBasedOrdinalIndex);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clearMultiValue(
    final String tableName,
    final String entityId,
    final int multiValueColumnOneBasedOrdinalIndex) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> DataWriterActionProvider.clearMultiValue(d, tableName, entityId, multiValueColumnOneBasedOrdinalIndex);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void deleteEntity(
    final String tableName,
    final String entityId,
    final String entitySaveStamp) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> DataWriterActionProvider.deleteEntity(d, tableName, entityId, entitySaveStamp);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void deleteMultiBackReferenceEntry(
    final String tableName,
    final String entityId,
    final int multiBackReferenceColumnOneBasedOrdinalIndex,
    final String backReferencedEntityId) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> //
    DataWriterActionProvider.deleteMultiBackReferenceEntry(
      d,
      tableName,
      entityId,
      multiBackReferenceColumnOneBasedOrdinalIndex,
      backReferencedEntityId);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void deleteMultiReferenceEntry(
    final String tableName,
    final String entityId,
    final int multiReferencedColumnOneBasedOrdinalIndex,
    final String referencedEntityId) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> //
    DataWriterActionProvider.deleteMultiReferenceEntry(
      d,
      tableName,
      entityId,
      multiReferencedColumnOneBasedOrdinalIndex,
      referencedEntityId);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void deleteMultiValueEntry(
    final String tableName,
    final String entityId,
    final int multiValueColumnOneBasedOrdinalIndex,
    final String entry) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> //
    DataWriterActionProvider.deleteMultiValueEntry(
      d,
      tableName,
      entityId,
      multiValueColumnOneBasedOrdinalIndex,
      entry);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void expectSchemaTimestamp(final ITime schemaTimestamp) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> DataWriterActionProvider.expectSchemaTimestamp(d, schemaTimestamp);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void expectTableContainsEntity(final String tableName, final String entityId) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> DataWriterActionProvider.expectTableContainsEntity(d, tableName, entityId);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getSaveCount() {
    return saveCount;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean hasUpdates() {
    return updater.containsAny();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void insertEntity(
    final String tableName,
    final String entityId,
    final Node<?> entityIndexNode,
    final Node<?> entityNode) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> DataWriterActionProvider.insertEntity(d, tableName, entityId, entityIndexNode, entityNode);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void insertMultiBackReferenceEntry(
    final String tableName,
    final String entityId,
    final int multiBackReferenceColumnOneBasedOrdinalIndex,
    final Node<?> multiBackReferenceEntryNode) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> //
    DataWriterActionProvider.insertMultiBackReferenceEntry(
      d,
      tableName,
      entityId,
      multiBackReferenceColumnOneBasedOrdinalIndex,
      multiBackReferenceEntryNode);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void insertMultiReferenceEntry(
    final String tableName,
    final String entityId,
    final int multiReferenceColumnOneBasedOrdinalIndex,
    final Node<?> multiReferenceEntryNode) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> //
    DataWriterActionProvider.insertMultiReferenceEntry(
      d,
      tableName,
      entityId,
      multiReferenceColumnOneBasedOrdinalIndex,
      multiReferenceEntryNode);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void insertMultiValueEntry(
    final String tableName,
    final String entityId,
    final int multiValueColumnOneBasedOrdinalIndex,
    final String value) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> //
    DataWriterActionProvider.insertMultiValueEntry(d, tableName, entityId, multiValueColumnOneBasedOrdinalIndex, value);

    updater.addUpdate(updateAction);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void reset() {
    updater.clear();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void saveChangesAndReset() {
    try {
      final var updatedNodeDatabase = MutableNode.fromNode(nodeDatabase);

      updater.updateObjectAndClear(updatedNodeDatabase);

      nodeDatabase.resetFromNode(updatedNodeDatabase);

      saveCount++;
    } finally {
      reset();
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void updateEntity(final EntityUpdateDto entityUpdate, final TableInfoDto tableView) {
    final Consumer<IMutableNode<?>> updateAction = //
    d -> DataWriterActionProvider.updateEntity(d, entityUpdate, tableView);

    updater.addUpdate(updateAction);
  }
}
