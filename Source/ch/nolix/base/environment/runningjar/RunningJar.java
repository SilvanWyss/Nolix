/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.environment.runningjar;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.errorcontrol.generalexception.WrapperException;
import ch.nolix.baseapi.generalcatalog.textcatalog.StringCatalog;

/**
 * @author Silvan Wyss
 */
public final class RunningJar {
  /**
   * Prevents that an instance of the {@link RunningJar} can be created.
   */
  private RunningJar() {
  }

  /**
   * @param path
   * @return the content of the resource with the given path of the running jar
   */
  public static String getResource(final String path) {
    final var stringBuilder = new StringBuilder();
    final var inputStream = RunningJar.class.getResourceAsStream("/" + path);
    try (
    final var bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
      var line = bufferedReader.readLine();
      while (line != null) {
        stringBuilder.append(line).append("\n");
        line = bufferedReader.readLine();
      }
      return stringBuilder.toString();
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * @param path
   * @return the bytes of the resource with the given path of the running jar
   */
  public static byte[] getResourceAsBytes(final String path) {
    final var inputStream = RunningJar.class.getResourceAsStream("/" + path);
    try {
      return inputStream.readAllBytes();
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }
  }

  /**
   * @param path
   * @return the lines of the resource with the given path of the running jar
   */
  public static ExtendedIterable<String> readLinesOfResource(final String path) {
    final ILinkedList<String> lines = LinkedList.createEmpty();
    final var inputStream = RunningJar.class.getResourceAsStream(StringCatalog.SLASH + path);
    final var inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);

    try (final var bufferedReader = new BufferedReader(inputStreamReader)) {
      String line;
      while ((line = bufferedReader.readLine()) != null) {
        lines.addAtEnd(line);
      }
    } catch (final IOException ioException) {
      throw WrapperException.forError(ioException);
    }

    return lines;
  }
}
