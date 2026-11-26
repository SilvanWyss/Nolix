/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.baseapi.environment.filesystem;

/**
 * A {@link IFileSystemItemAccessor} can access a given file system item. A file
 * system item is a file or a folder.
 *
 * @author Silvan Wyss
 */
public interface IFileSystemItemAccessor {
  /**
   * @return the extension of the name of the file system item of the current
   *         {@link IFileSystemItemAccessor}
   */
  String getExtension();

  /**
   * @return the name of the file system item of the current
   *         {@link IFileSystemItemAccessor}
   */
  String getName();

  /**
   * @return a new {@link IFolderAccessor} to the parent folder of the file system
   *         item of the current {@link IFileSystemItemAccessor}
   */
  IFolderAccessor getParentFolderAccessor();

  /**
   * @return the path of the file system item of the current
   *         {@link IFileSystemItemAccessor}
   */
  String getPath();

  /**
   * @return the size of the file system item of the current
   *         {@link IFileSystemItemAccessor} in bytes
   */
  long getSizeInBytes();

  /**
   * @param extension
   * @return true if the file system item of the current
   *         {@link IFileSystemItemAccessor} has the given extension, false
   *         otherwise
   */
  boolean hasExtension(String extension);

  /**
   * @return true if the file system item of the current
   *         {@link IFileSystemItemAccessor} is a file in the file system on the
   *         local machine, false otherwise
   */
  boolean isFile();

  /**
   * @return true if the file system item of the current
   *         {@link IFileSystemItemAccessor} is a folder in the file system on the
   *         local machine, false otherwise
   */
  boolean isFolder();
}
