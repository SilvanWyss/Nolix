/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.model;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.validation.validator.Validator;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.system.objectschema.modelvalidator.DatabaseValidator;
import ch.nolix.systemapi.midschema.adapter.SchemaAdapter;
import ch.nolix.systemapi.objectschema.model.IDatabase;
import ch.nolix.systemapi.objectschema.model.ITable;

/**
 * @author Silvan Wyss
 */
public final class Database extends AbstractSchemaObject implements IDatabase {
  private static final DatabaseValidator DATABASE_VALIDATOR = new DatabaseValidator();

  private final String memberName;

  private boolean loadedTablesFromDatabase;

  private final SchemaAdapter midSchemaAdapter;

  private final LinkedList<ITable> tables = LinkedList.createEmpty();

  /**
   * Creates a new {@link Database} with the given name and midSchemaAdapter.
   * 
   * @param name
   * @param midSchemaAdapter
   */
  private Database(final String name, final SchemaAdapter midSchemaAdapter) {
    DATABASE_VALIDATOR.assertCanSetGivenNameToDatabase(name);
    Validator.assertThat(midSchemaAdapter).thatIsNamed("mid schema adapter").isNotNull();

    this.memberName = name;
    this.midSchemaAdapter = midSchemaAdapter;

    setLoaded();
  }

  /**
   * @param name
   * @param midSchemaAdapter
   * @return a new {@link Database} with the given name and midSchemaAdapter
   */
  public static Database withNameAndMidSchemaAdapter(final String name, final SchemaAdapter midSchemaAdapter) {
    return new Database(name, midSchemaAdapter);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Database addTable(final ITable table) {
    DATABASE_VALIDATOR.assertCanAddGivenTable(this, table);
    DatabaseMutationExecutor.addTableToDatabase(this, (Table) table);

    return this;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Database createTableWithName(final String name) {
    final var table = Table.withName(name);

    return addTable(table);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getName() {
    return memberName;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<ITable> getStoredTables() {
    loadTablesFromDatabaseIfNeeded();

    return tables;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getTableCount() {
    if (!isConnectedWithRealDatabase() || hasLoadedTablesFromDatabase()) {
      return tables.getCount();
    }

    return midSchemaAdapter.getTableCount();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isConnectedWithRealDatabase() {
    return midSchemaAdapter != null;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void noteClose() {
    // Does not call getStoredTables method to avoid that the tables are loaded from the database.
    for (final var t : tables) {
      ((Table) t).close();
    }
  }

  /**
   * Adds the given table to the current {@link Database}.
   * 
   * @param table
   */
  void addTableAttribute(final ITable table) {
    tables.addAtEnd(table);
  }

  /**
   * @return the mid schema adapter of the current {@link Database}
   * @throws RuntimeException if the current {@link Database} is not connected
   *                          with a real database
   */
  SchemaAdapter getStoredMidSchemaAdapter() {
    DATABASE_VALIDATOR.assertIsConnectedWithRealDatabase(this);

    return midSchemaAdapter;
  }

  /**
   * Removes the given table from the current {@link Database}.
   * 
   * @param table
   */
  void removeTableAttribute(final Table table) {
    tables.removeStrictlyFirstOccurrenceOf(table);
  }

  /**
   * @return true if the current {@link Database} has loaded its tables from the
   *         database, false otherwise
   */
  private boolean hasLoadedTablesFromDatabase() {
    return loadedTablesFromDatabase;
  }

  /**
   * Loads the tables of the current {@link Database} from the database.
   */
  private void loadTablesFromDatabase() {
    final var loadedTables = TableLoader.loadTables(getStoredMidSchemaAdapter());

    for (final var t : loadedTables) {
      t.setParentDatabase(this);
      tables.addAtEnd(t);
    }

    loadedTablesFromDatabase = true;
  }

  /**
   * Loads the tables of the current {@link Database} from the database if this is
   * needed.
   */
  private void loadTablesFromDatabaseIfNeeded() {
    if (needsToLoadTablesFromDatabase()) {
      loadTablesFromDatabase();
    }
  }

  /**
   * @return true if the current {@link Database} needs to load its tables from
   *         the database, false otherwise
   */
  private boolean needsToLoadTablesFromDatabase() {
    return isLoaded() && !hasLoadedTablesFromDatabase();
  }
}
