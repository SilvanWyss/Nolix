/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.graphic.color;

import java.lang.reflect.Field;

import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.datastructure.pair.Pair;
import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.datastructure.pair.IPair;
import ch.nolix.systemapi.graphic.color.IColor;

/**
 * @author Silvan Wyss
 */
public final class X11ColorCatalogExtractor {
  private static final String STRING_CONSTANT_POSTFIX = "_STRING";

  /**
   * Prevents that an instance of the {@link X11ColorCatalogExtractor} can be
   * created.
   */
  private X11ColorCatalogExtractor() {
  }

  /**
   * @param paramClass
   * @return the names and values of the color constants of the given paramClass
   */
  public static ExtendedIterable<IPair<String, IColor>> getColorConstantsFromClass(final Class<?> paramClass) {
    final LinkedList<IPair<String, IColor>> x11Colors = LinkedList.createEmpty();
    final var colorStringFields = getColorNameConstantFields(paramClass);
    final var colorFields = getColorFields(paramClass);

    for (final var f : colorStringFields) {
      final var colorStringFieldName = f.getName();
      final var colorField = colorFields.removeAndGetStoredFirst(cf -> colorStringFieldName.startsWith(cf.getName()));

      x11Colors.addAtEnd(
        Pair.withElement1AndElement2(
          ReflectionTool.getValueOfStaticField(f),
          ReflectionTool.getValueOfStaticField(colorField)));
    }

    return x11Colors;
  }

  /**
   * @param field
   * @return true if the given field declares a color, false otherwise
   */
  private static boolean declaresColor(final Field field) {
    return //
    ReflectionTool.isStatic(field)
    && ReflectionTool.canStoreValueOfTypeOrSuperType(field, Color.class);
  }

  /**
   * @param field
   * @return true if the given field declares a color name, false otherwise
   */
  private static boolean declaresColorName(final Field field) {
    return ReflectionTool.isStatic(field) && field.getName().endsWith(STRING_CONSTANT_POSTFIX);
  }

  /**
   * @param paramClass
   * @return the fields of the given paramClass that declare a color
   */
  private static ILinkedList<Field> getColorFields(final Class<?> paramClass) {
    final ILinkedList<Field> colorFields = LinkedList.createEmpty();

    for (final var f : paramClass.getDeclaredFields()) {
      if (declaresColor(f)) {
        colorFields.addAtEnd(f);
      }
    }

    return colorFields;
  }

  /**
   * @param paramClass
   * @return the fields of the given paramClass that declare a color name
   */
  private static ILinkedList<Field> getColorNameConstantFields(final Class<?> paramClass) {
    final ILinkedList<Field> colorNameConstantFields = LinkedList.createEmpty();

    for (final var f : paramClass.getDeclaredFields()) {
      if (declaresColorName(f)) {
        colorNameConstantFields.addAtEnd(f);
      }
    }

    return colorNameConstantFields;
  }
}
