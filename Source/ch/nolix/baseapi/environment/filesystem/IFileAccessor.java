/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.environment.filesystem;

import ch.nolix.baseapi.datastructure.list.ILinkedList;

/**
 * @author Silvan Wyss
 */
public interface IFileAccessor extends IFileSystemItemAccessor {
  /**
   * Clears the file of this file accessor. Deletes the content of the file of
   * this file accessor, but not the file itself.
   */
  void clearFile();

  /**
   * Overwrites the file of this file accessor with the given content.
   * 
   * @param content
   * @throws RuntimeException if an error occurs
   */
  void overwriteFile(String content);

  /**
   * Overwrites the file of this file accessor with the given bytes.
   * 
   * @param bytes
   * @throws RuntimeException if an error occurs
   */
  void overwriteFile(byte[] bytes);

  /**
   * Reads the content of the file of this file accessor.
   * 
   * @return the content of the file of this file accessor
   * @throws RuntimeException if an error occurs
   */
  String readFile();

  /**
   * Reads the content of the file of this file accessor to bytes.
   * 
   * @return the bytes of the file of this file accessor
   * @throws RuntimeException if an error occurs
   */
  byte[] readFileToBytes();

  /**
   * Reads the content of the file of this file accessor to lines.
   * 
   * @return the lines of the file of this file accessor
   * @throws RuntimeException if an error occurs
   */
  ILinkedList<String> readFileToLines();
}
