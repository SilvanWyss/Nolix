/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.objectschema.model;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ClosedArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.DeletedArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.NewArgumentException;
import ch.nolix.systemapi.database.databaseobject.DatabaseObject;
import ch.nolix.systemapi.database.databaseobject.DatabaseObjectState;

abstract class AbstractSchemaObject implements DatabaseObject {
  private DatabaseObjectState state = DatabaseObjectState.NEW;

  /**
   * {@inheritDoc}
   */
  @Override
  public final DatabaseObjectState getState() {
    return state;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isClosed() {
    return getState() == DatabaseObjectState.CLOSED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isDeleted() {
    return getState() == DatabaseObjectState.DELETED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isEdited() {
    return getState() == DatabaseObjectState.EDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isLoaded() {
    return getState() == DatabaseObjectState.UNEDITED;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public final boolean isNew() {
    return getState() == DatabaseObjectState.NEW;
  }

  /**
   * Notes that the current {@link AbstractSchemaObject} is closed.
   */
  protected abstract void noteClose();

  /**
   * Closes the current {@link AbstractSchemaObject}.
   */
  final void close() {
    state = DatabaseObjectState.CLOSED;

    noteClose();
  }

  /**
   * Sets the current {@link AbstractSchemaObject} as deleted.
   * 
   * @throws RuntimeException if the current {@link AbstractSchemaObject} cannot
   *                          be deleted in its current state
   */
  final void setDeleted() {
    state = switch (getState()) {
      case NEW ->
        throw NewArgumentException.forArgument(this);
      case UNEDITED, EDITED ->
        DatabaseObjectState.DELETED;
      case DELETED ->
        throw DeletedArgumentException.forArgument(this);
      case CLOSED ->
        throw ClosedArgumentException.forArgument(this);
      default ->
        throw InvalidArgumentException.forArgument(getState());
    };
  }

  /**
   * Sets the current {@link AbstractSchemaObject} as edited.
   * 
   * @throws RuntimeException if the current {@link AbstractSchemaObject} cannot
   *                          be edited in its current state
   */
  final void setEdited() {
    final var localState = getState();

    switch (localState) {
      case NEW:
        break;
      case UNEDITED:
        state = DatabaseObjectState.EDITED;
        break;
      case EDITED:
        break;
      case DELETED:
        throw DeletedArgumentException.forArgument(this);
      case CLOSED:
        throw ClosedArgumentException.forArgument(this);
      default:
        throw InvalidArgumentException.forArgument(localState);
    }
  }

  /**
   * Sets the current {@link AbstractSchemaObject} as loaded.
   * 
   * @throws RuntimeException if the current {@link AbstractSchemaObject} is not
   *                          new
   */
  final void setLoaded() {
    state = switch (getState()) {
      case NEW ->
        DatabaseObjectState.UNEDITED;
      case UNEDITED ->
        throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "is already loaded");
      case EDITED ->
        throw InvalidArgumentException.forArgumentAndErrorPredicate(this, "is already edited");
      case DELETED ->
        throw DeletedArgumentException.forArgument(this);
      case CLOSED ->
        throw ClosedArgumentException.forArgument(this);
    };
  }
}
