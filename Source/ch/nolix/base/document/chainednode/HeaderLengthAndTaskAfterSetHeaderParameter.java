/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.document.chainednode;

import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

record HeaderLengthAndTaskAfterSetHeaderParameter(int headerLength, TaskAfterSetHeader taskAfterSetHeader) {
  /**
   * Creates a new {@link HeaderLengthAndTaskAfterSetHeaderParameter} with the
   * given headerLength and taskAfterSetHeader.
   * 
   * @param headerLength
   * @param taskAfterSetHeader
   */
  public HeaderLengthAndTaskAfterSetHeaderParameter( // NOSONAR: This constructor does more than the default one.
    final int headerLength,
    final TaskAfterSetHeader taskAfterSetHeader) {
    if (taskAfterSetHeader == null) {
      throw ArgumentIsNullException.forArgumentName("task after header");
    }

    this.headerLength = headerLength;
    this.taskAfterSetHeader = taskAfterSetHeader;
  }

  /**
   * @return the header length of the current
   *         {@link HeaderLengthAndTaskAfterSetHeaderParameter}
   */
  public int getHeaderLength() {
    return headerLength;
  }

  /**
   * @return the {@link TaskAfterSetHeader} of the current
   *         {@link HeaderLengthAndTaskAfterSetHeaderParameter}
   */
  public TaskAfterSetHeader getTaskAfterSetHeader() {
    return taskAfterSetHeader;
  }
}
