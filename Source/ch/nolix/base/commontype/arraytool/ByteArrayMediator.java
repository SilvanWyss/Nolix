/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.commontype.arraytool;

import ch.nolix.baseapi.commontype.arraytool.IByteArrayMediator;
import ch.nolix.baseapi.commontype.arraytool.IByteArrayWithStartIndexMediator;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;

/**
 * @author Silvan Wyss
 */
public final class ByteArrayMediator implements IByteArrayMediator {
  private final byte[] byteArray;

  /**
   * Creates a new {@link ByteArrayMediator} with the given byteArray.
   * 
   * @param byteArray
   */
  private ByteArrayMediator(final byte[] byteArray) {
    if (byteArray == null) {
      throw ArgumentIsNullException.forArgumentName("byte array");
    }

    this.byteArray = byteArray; // NOSONAR: A ByteArrayMediator operates on the original instance.
  }

  /**
   * @param byteArray
   * @return a new {@link ByteArrayMediator} for the given byteArray
   */
  public static ByteArrayMediator forByteArray(final byte[] byteArray) {
    return new ByteArrayMediator(byteArray);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IByteArrayWithStartIndexMediator fromIndex(final int index) {
    return ByteArrayWithStartIndexMediator.forByteArrayAndStartIndex(byteArray, index);
  }
}
