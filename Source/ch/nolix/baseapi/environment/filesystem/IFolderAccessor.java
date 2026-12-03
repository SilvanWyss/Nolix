/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.environment.filesystem;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;

/**
 * @author Silvan Wyss
 */
public interface IFolderAccessor extends IFileSystemItemAccessor {
  /**
   * @param relativePath
   * @return true if the folder of the current {@link IFolderAccessor} contains an
   *         item with the given relative path, false otherwise
   */
  boolean containsItem(String relativePath);

  /**
   * Creates a new empty file with the given relative path in the folder of the
   * current {@link IFolderAccessor}.
   * 
   * @param relativePath
   * @return a new {@link IFileAccessor} for the created file
   * @throws RuntimeException if there exists already a file system item with the
   *                          given relative path in the folder of the current
   *                          {@link IFolderAccessor}
   */
  IFileAccessor createFile(String relativePath);

  /**
   * Creates a new empty folder with the given relative path in the folder of the
   * current {@link IFolderAccessor}.
   * 
   * @param relativePath
   * @return a new {@link IFolderAccessor} for the created folder
   * @throws RuntimeException if there exists already a file system item with the
   *                          given relative path in the folder of the current
   *                          {@link IFolderAccessor}
   */
  IFolderAccessor createFolder(String relativePath);

  /**
   * Deletes the file system item with the given relative path from the folder of
   * the current {@link IFolderAccessor} if it exists.
   * 
   * @param relativePath
   */
  void deleteFileSystemItem(String relativePath);

  /**
   * @return new {@link IFileAccessor}s for the files in the folder of the current
   *         {@link IFolderAccessor}
   */
  ExtendedIterable<IFileAccessor> getFileAccessors();

  /**
   * @param extension
   * @return a new {@link IFileAccessor}s for the files in the folder of the
   *         current {@link IFolderAccessor}, that have the given extension
   */
  ExtendedIterable<IFileAccessor> getFileAccessors(String extension);

  /**
   * @param extension
   * @return new {@link IFileAccessor} for the files in the folder of the current
   *         {@link IFolderAccessor}, that have the given extension, recursively
   */
  ExtendedIterable<IFileAccessor> getFileAccessorsRecursively(String extension);

  /**
   * @return new {@link IFileAccessor} for the files in the folder of the current
   *         {@link IFolderAccessor} recursively
   */
  ILinkedList<IFileAccessor> getFileAccessorsRecursively();

  /**
   * @return new {@link IFileSystemItemAccessor}s to the file system items in the
   *         folder of the current {@link IFolderAccessor}
   */
  ExtendedIterable<IFileSystemItemAccessor> getFileSystemItemAccessors();

  /**
   * @param relativePath
   * @return a new {@link IFolderAccessor} for the folder with the given relative
   *         path in the folder of the current {@link IFolderAccessor}
   */
  IFolderAccessor getFolderAccessor(String relativePath);

  /**
   * Reads the content of the file with the given relative path.
   * 
   * @param relativePath
   * @return the content of the file with the given relative path
   * @throws RuntimeException if there does not exist a file with the given
   *                          relative path in the folder of the current
   *                          {@link IFolderAccessor}
   * @throws RuntimeException if an error occurs
   */
  String readFile(String relativePath);
}
