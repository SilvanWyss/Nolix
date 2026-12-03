/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.sqlmiddata.loader;

import ch.nolix.base.sql.connection.AbstractSqlConnection;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.sql.connection.ISqlConnection;
import ch.nolix.system.middata.valuemapper.ValueMapper;
import ch.nolix.system.sqlmiddata.modelmapper.MultiBackReferenceEntryDtoMapper;
import ch.nolix.system.sqlmiddata.modelmapper.MultiReferenceEntryDtoMapper;
import ch.nolix.system.sqlmiddata.querycreator.EntityQueryCreator;
import ch.nolix.system.sqlmiddata.querycreator.MultiBackReferenceQueryCreator;
import ch.nolix.system.sqlmiddata.querycreator.MultiReferenceQueryCreator;
import ch.nolix.system.sqlmiddata.querycreator.MultiValueQueryCreator;
import ch.nolix.system.time.main.Time;
import ch.nolix.systemapi.middata.model.MultiBackReferenceEntryDto;
import ch.nolix.systemapi.middata.model.MultiReferenceEntryDto;
import ch.nolix.systemapi.midschema.structure.TableIdentification;
import ch.nolix.systemapi.midschemainfo.model.ColumnInfoDto;
import ch.nolix.systemapi.midschemainfo.model.DatabaseInfoDto;
import ch.nolix.systemapi.sqlmiddata.loader.IInternalDataReader;
import ch.nolix.systemapi.time.main.ITime;

/**
 * @author Silvan Wyss
 */
public final class InternalDataReader implements IInternalDataReader {
  private static final EntityQueryCreator ENTITY_QUERY_CREATOR = new EntityQueryCreator();

  private static final MultiValueQueryCreator MULTI_VALUE_QUERY_CREATOR = new MultiValueQueryCreator();

  private static final MultiReferenceQueryCreator MULTI_REFERENCE_QUERY_CREATOR = new MultiReferenceQueryCreator();

  private static final MultiBackReferenceQueryCreator MULTI_BACK_REFERENCE_QUERY_CREATOR = //
  new MultiBackReferenceQueryCreator();

  private static final MultiReferenceEntryDtoMapper MULTI_REFERENCE_ENTRY_DTO_MAPPER = //
  new MultiReferenceEntryDtoMapper();

  private static final MultiBackReferenceEntryDtoMapper MULTI_BACK_REFERENCE_ENTRY_DTO_MAPPER = //
  new MultiBackReferenceEntryDtoMapper();

  private static final ValueMapper VALUE_MAPPER = new ValueMapper();

  private final String databaseName;

  private final ISqlConnection sqlConnection;

  /**
   * Creates a new {@link InternalDataReader} with the given databaseName and
   * sqlConnection.
   * 
   * @param databaseName
   * @param sqlConnection
   */
  private InternalDataReader(final String databaseName, final ISqlConnection sqlConnection) {
    Validator.assertThat(databaseName).thatIsNamed("database name").isNotBlank();
    Validator.assertThat(sqlConnection).thatIsNamed(AbstractSqlConnection.class).isNotNull();

    this.databaseName = databaseName;
    this.sqlConnection = sqlConnection;

    sqlConnection.executeStatement("USE " + databaseName);
  }

  /**
   * @param databaseName
   * @param sqlConnection
   * @return a new {@link InternalDataReader} for the database with the given
   *         databaseName using the given sqlConnection
   */
  public static InternalDataReader withDatabaseNameAndSqlConnection(
    final String databaseName,
    final ISqlConnection sqlConnection) {
    return new InternalDataReader(databaseName, sqlConnection);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getDatabaseName() {
    return databaseName;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getEntityCount(final String tableName) {
    final var query = ENTITY_QUERY_CREATOR.createQueryToCountEntities(tableName);
    final var sqlRecord = sqlConnection.getSingleRecordFromQuery(query);

    return Integer.valueOf(sqlRecord.getStoredSingle());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ITime getSchemaTimestamp() {
    return //
    Time.fromString(
      sqlConnection
        .getSingleRecordFromQuery(ENTITY_QUERY_CREATOR.createQueryToLoadSchemaTimestamp())
        .getStoredAtOneBasedIndex(1));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<MultiBackReferenceEntryDto> loadMultiBackReferenceEntries(
    final TableIdentification table,
    final String entityId,
    final String multiBackReferenceColumnId) {
    final var tableName = table.tableName();

    final var query = //
    MULTI_BACK_REFERENCE_QUERY_CREATOR.createQueryToLoadMultiBackReferenceEntries(entityId, multiBackReferenceColumnId);

    final var sqlRecords = sqlConnection.getRecordsFromQuery(query);

    return //
    MULTI_BACK_REFERENCE_ENTRY_DTO_MAPPER.mapMultiBackReferenceEntrySqlRecordsToMultiBackReferenceEntryDtos(
      sqlRecords,
      tableName);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<String> loadMultiBackReferenceEntriesIds(
    final String entityId,
    final String multiBackReferenceColumnId) {
    final var query = //
    MULTI_BACK_REFERENCE_QUERY_CREATOR.createQueryToLoadMultiBackReferenceEntriesIds(
      entityId,
      multiBackReferenceColumnId);

    return sqlConnection.getRecordsFromQuery(query).to(r -> r.getStoredAtOneBasedIndex(1));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<MultiReferenceEntryDto> loadMultiReferenceEntries(
    final String entityId,
    final String multiReferenceColumnId,
    final DatabaseInfoDto databaseView) {
    final var query = //
    MULTI_REFERENCE_QUERY_CREATOR.createQueryToLoadMultiReferenceEntries(entityId, multiReferenceColumnId);

    final var sqlRecords = sqlConnection.getRecordsFromQuery(query);

    return //
    sqlRecords.to(
      r -> MULTI_REFERENCE_ENTRY_DTO_MAPPER.mapMultiReferenceEntrySqlRecordToMultiReferenceEntryDto(r, databaseView));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<Object> loadMultiValueEntries(
    final String entityId,
    final ColumnInfoDto multiValueColumnView) {
    return //
    sqlConnection
      .getRecordsFromQuery(
        MULTI_VALUE_QUERY_CREATOR.createQueryToLoadMultiValueEntries(
          entityId,
          multiValueColumnView.id()))
      .to(r -> VALUE_MAPPER.mapStringToValue(r.getStoredAtOneBasedIndex(1), multiValueColumnView.dataType()));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean tableContainsEntityWithGivenId(final String tableName, final String id) {
    final var entityCount = Integer.valueOf(
      sqlConnection
        .getSingleRecordFromQuery(ENTITY_QUERY_CREATOR.createQueryToCountEntitiesWithGivenId(tableName, id))
        .getStoredAtOneBasedIndex(1));

    return entityCount > 0;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean tableContainsEntityWithGivenValueAtGivenColumn(
    final String tableName,
    final ColumnInfoDto columnView,
    final String value) {
    final var fieldType = columnView.fieldType();

    return //
    switch (fieldType) {
      case VALUE_FIELD, OPTIONAL_VALUE_FIELD, REFERENCE, OPTIONAL_REFERENCE, BACK_REFERENCE, OPTIONAL_BACK_REFERENCE ->
        tableContainsEntityWithGivenValueAtGivenSingleColumn(
          tableName,
          columnView.name(),
          value);
      case MULTI_VALUE_FIELD ->
        multiValueEntryExistsForGivenColumnAndValue(columnView.id(), value);
      case MULTI_REFERENCE ->
        multiReferenceEntryExistsForGivenColumnAndReferencedEntity(columnView.id(), value);
      default ->
        throw InvalidArgumentException.forArgument(fieldType);
    };
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean tableContainsEntityWithGivenValueAtGivenColumnIgnoringGivenEntities(
    final String tableName,
    final ColumnInfoDto columnView,
    final String value,
    final ExtendedIterable<String> entitiesToIgnoreIds) {
    final var fieldType = columnView.fieldType();

    return //
    switch (fieldType) {
      case VALUE_FIELD, OPTIONAL_VALUE_FIELD, REFERENCE, OPTIONAL_REFERENCE, BACK_REFERENCE, OPTIONAL_BACK_REFERENCE ->
        tableContainsEntityWithGivenValueAtGivenSingleColumnIgnoringGivenEntities(
          tableName,
          columnView.name(),
          value,
          entitiesToIgnoreIds);
      case MULTI_VALUE_FIELD ->
        multiValueEntryExistsForGivenColumnAndValueIgnoringGivenEntities(
          columnView.id(),
          value,
          entitiesToIgnoreIds);
      case MULTI_REFERENCE ->
        multiReferenceEntryExistsForGivenColumnAndReferencedEntityIgnoringGivenEntities(
          columnView.id(),
          value,
          entitiesToIgnoreIds);
      default ->
        throw InvalidArgumentException.forArgument(fieldType);
    };
  }

  /**
   * @param columnId
   * @param referencedEntityId
   * @return true if there exists a multi reference entry for the given columnId
   *         and the given referencedEntityId, false otherwise
   */
  private boolean multiReferenceEntryExistsForGivenColumnAndReferencedEntity(
    final String columnId,
    final String referencedEntityId) {
    return //
    sqlConnection.getRecordsFromQuery(
      MULTI_REFERENCE_QUERY_CREATOR
        .createQueryToLoadOptionalFirstMultiReferenceEntry(
          columnId,
          referencedEntityId))
      .containsAny();
  }

  /**
   * @param columnId
   * @param referencedEntityId
   * @param entitiesToIgnoreIds
   * @return true if there exists a multi reference entry for the given columnId
   *         and the given referencedEntityId, ignoring the entities with the
   *         given entitiesToIgnoreIds, false otherwise
   */
  private boolean multiReferenceEntryExistsForGivenColumnAndReferencedEntityIgnoringGivenEntities(
    final String columnId,
    final String referencedEntityId,
    final ExtendedIterable<String> entitiesToIgnoreIds) {
    final var query = //
    MULTI_REFERENCE_QUERY_CREATOR
      .createQueryToCountMultiReferenceEntriesForGivenColumnAndReferencedEntityIgnoringGivenEntities(
        columnId,
        referencedEntityId,
        entitiesToIgnoreIds);

    final var localRecord = sqlConnection.getSingleRecordFromQuery(query);
    final var entityCount = Integer.valueOf(localRecord.getStoredFirstNonNull());

    return entityCount > 0;
  }

  /**
   * @param columnId
   * @param value
   * @return true if there exists a multi value entry for the given columnId and
   *         the given value, false otherwise
   */
  private boolean multiValueEntryExistsForGivenColumnAndValue(
    final String columnId,
    final String value) {
    return //
    sqlConnection.getRecordsFromQuery(
      MULTI_VALUE_QUERY_CREATOR.createQueryToLoadOneOrNoneMultiValueEntryForGivenColumnAndValue(
        columnId,
        value))
      .containsAny();
  }

  /**
   * @param columnId
   * @param value
   * @param entitiesToIgnoreIds
   * @return true if there exists a multi value entry for the given columnId and
   *         the given value, ignoring the entities with the given
   *         entitiesToIgnoreIds, false otherwise
   */
  private boolean multiValueEntryExistsForGivenColumnAndValueIgnoringGivenEntities(
    final String columnId,
    final String value,
    final ExtendedIterable<String> entitiesToIgnoreIds) {
    final var query = //
    MULTI_VALUE_QUERY_CREATOR.createQueryToCountMultiValueEntriesForGivenColumnAndValueIgnoringGivenEntities(
      columnId,
      value,
      entitiesToIgnoreIds);

    final var localRecord = sqlConnection.getSingleRecordFromQuery(query);
    final var entityCount = Integer.valueOf(localRecord.getStoredFirstNonNull());

    return entityCount > 0;
  }

  /**
   * @param tableName
   * @param singleColumnName
   * @param value
   * @return true if the table with the given tableName contains an entity with
   *         the given value at the single column with the given singleColumnName,
   *         false otherwise
   */
  private boolean tableContainsEntityWithGivenValueAtGivenSingleColumn(
    final String tableName,
    final String singleColumnName,
    final String value) {
    return //
    Integer.valueOf(
      sqlConnection.getSingleRecordFromQuery(
        ENTITY_QUERY_CREATOR.createQueryToCountEntitiesWithGivenValueAtGivenColumn(
          tableName,
          singleColumnName,
          value))
        .getStoredAtOneBasedIndex(1)) > 0;
  }

  /**
   * @param tableName
   * @param columnName
   * @param value
   * @param entitiesToIgnoreIds
   * @return true if the table with the given tableName contains an entity with
   *         the given value at the single column with the given columnName,
   *         ignoring the entities with the given entitiesToIgnoreIds, false
   *         otherwise
   */
  private boolean tableContainsEntityWithGivenValueAtGivenSingleColumnIgnoringGivenEntities(
    final String tableName,
    final String columnName,
    final String value,
    final ExtendedIterable<String> entitiesToIgnoreIds) {
    final var query = //
    ENTITY_QUERY_CREATOR.createQueryToCountEntitiesWithGivenValueAtGivenColumnIgnoringGivenEntities(
      tableName,
      columnName,
      value,
      entitiesToIgnoreIds);

    final var localRecord = sqlConnection.getSingleRecordFromQuery(query);
    final var entityCount = Integer.valueOf(localRecord.getStoredFirstNonNull());

    return entityCount > 0;
  }
}
