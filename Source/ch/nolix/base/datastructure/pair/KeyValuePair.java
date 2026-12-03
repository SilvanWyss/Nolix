/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.datastructure.pair;

import ch.nolix.base.commontype.stringtool.StringTool;
import ch.nolix.baseapi.datastructure.pair.IKeyValuePair;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.ArgumentIsNullException;
import ch.nolix.baseapi.generalcatalog.variablenamecatalog.LowerCaseVariableNameCatalog;

/**
 * @author Silvan Wyss
 * @param <K> the type of the key of of a {@link KeyValuePair}.
 * @param <V> the type of the value of of a {@link KeyValuePair}.
 */
public final class KeyValuePair<K, V> implements IKeyValuePair<K, V> {
  private final K key;

  private final V value;

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * Creates a new {@link KeyValuePair} with the given key and value.
   * 
   * @param key
   * @param value
   */
  private KeyValuePair(final K key, final V value) {
    if (key == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.KEY);
    }

    if (value == null) {
      throw ArgumentIsNullException.forArgumentName(LowerCaseVariableNameCatalog.VALUE);
    }

    this.key = key;
    this.value = value;
  }

  /**
   * @param key
   * @param value
   * @param <K2>  the type of the given key
   * @param <V2>  the type of the given value
   * @return a new {@link KeyValuePair} with the given key and value
   */
  public static <K2, V2> KeyValuePair<K2, V2> withKeyAndValue(final K2 key, final V2 value) {
    return new KeyValuePair<>(key, value);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public K getKey() {
    return key;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public V getStoredValue() {
    return value;
  }

  // For a better performance, this implementation does not use all available comfort methods.
  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    return StringTool.getInParentheses(key + ";" + value);
  }
}
