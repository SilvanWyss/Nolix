/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.filesystem;

import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.environment.filesystem.IFileAccessor;
import ch.nolix.baseapi.environment.filesystem.IFileSystemItemAccessor;
import ch.nolix.baseapi.environment.filesystem.IFolderAccessor;
import ch.nolix.baseapi.errorcontrol.invalidargumentexception.InvalidArgumentException;

/**
 * A {@link FolderAccessor} can access a folder.
 * 
 * @author Silvan Wyss
 */
public final class FolderAccessor extends AbstractFileSystemItemAccessor implements IFolderAccessor {
  /**
   * Creates a new {@link FolderAccessor} for the folder with the given
   * folderPath.
   * 
   * @param folderPath
   * @throws RuntimeException if there does not exist a folder with the given
   *                          folderPath in the file system on the local machine
   */
  private FolderAccessor(final String folderPath) {
    if (!FileSystemAccessor.isFolder(folderPath)) {
      throw //
      InvalidArgumentException.forArgumentAndArgumentNameAndErrorPredicate(
        folderPath,
        "folder path",
        "is not a folder");
    }

    super(folderPath);
  }

  /**
   * @param folderPath
   * @return a new {@link FolderAccessor} for the folder for the given folderPath
   * @throws RuntimeException if there does not exist a folder with the given
   *                          folderPath in the file system on the local machine
   */
  public static FolderAccessor forFolderPath(final String folderPath) {
    return new FolderAccessor(folderPath);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean containsItem(final String relativePath) {
    return FileSystemAccessor.exists(getPath() + "/" + relativePath);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IFileAccessor createFile(final String relativePath) {
    return FileSystemAccessor.createFile(getPath() + "/" + relativePath);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IFolderAccessor createFolder(final String relativePath) {
    return FileSystemAccessor.createFolder(getPath() + "/" + relativePath);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void deleteFileSystemItem(final String relativePath) {
    FileSystemAccessor.deleteFileSystemItem(getPath() + "/" + relativePath);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<IFileAccessor> getFileAccessors() {
    return FileSystemAccessor.getFileAccessors(getPath());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<IFileAccessor> getFileAccessors(final String extension) {
    return FileSystemAccessor.getFileAccessors(getPath(), extension);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<IFileAccessor> getFileAccessorsRecursively(final String extension) {
    return getFileAccessorsRecursively().getStoredSelected(fa -> fa.hasExtension(extension));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ILinkedList<IFileAccessor> getFileAccessorsRecursively() {
    return FileSystemAccessor.getFileAccessorsRecursively(getPath());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ExtendedIterable<IFileSystemItemAccessor> getFileSystemItemAccessors() {
    return FileSystemAccessor.getFileSystemItemAccessors(getPath());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IFolderAccessor getFolderAccessor(final String relativePath) {
    return new FolderAccessor(getPath() + "/" + relativePath);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String readFile(final String relativePath) {
    return FileAccessor.withFilePath(getPath() + "/" + relativePath).readFile();
  }
}
