/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.basetest.reflection.reflectionexaminer;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.datastructure.arraylist.ArrayList;
import ch.nolix.base.datastructure.extendediterable.AbstractExtendedIterable;
import ch.nolix.base.datastructure.linkedlist.LinkedList;
import ch.nolix.base.datastructure.matrix.MutableMatrix;
import ch.nolix.base.reflection.reflectionexaminer.FieldExaminer;
import ch.nolix.baseapi.datastructure.extendediterable.ExtendedIterable;
import ch.nolix.baseapi.datastructure.list.IArrayList;
import ch.nolix.baseapi.datastructure.list.ILinkedList;
import ch.nolix.baseapi.datastructure.matrix.IMatrix;

/**
 * @author Silvan Wyss
 */
final class FieldExaminerTest {
  private static final class Lecture {
    @SuppressWarnings("unused")
    public LinkedList<String> students;
  }

  @Test
  void testCase_canStoreValueOfTypeOrSuperType_1a() throws NoSuchFieldException {
    // setup
    final var studentsField = Lecture.class.getField("students");
    final var testUnit = new FieldExaminer();

    // execute
    final var result = testUnit.canStoreValueOfTypeOrSuperType(studentsField, LinkedList.class);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_canStoreValueOfTypeOrSuperType_1b() throws NoSuchFieldException {
    // setup
    final var studentsField = Lecture.class.getField("students");
    final var testUnit = new FieldExaminer();

    // execute
    final var result = testUnit.canStoreValueOfTypeOrSuperType(studentsField, AbstractExtendedIterable.class);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_canStoreValueOfTypeOrSuperType_2a() throws NoSuchFieldException {
    // setup
    final var studentsField = Lecture.class.getField("students");
    final var testUnit = new FieldExaminer();

    // execute
    final var result = testUnit.canStoreValueOfTypeOrSuperType(studentsField, ILinkedList.class);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_canStoreValueOfTypeOrSuperType_2b() throws NoSuchFieldException {
    // setup
    final var studentsField = Lecture.class.getField("students");
    final var testUnit = new FieldExaminer();

    // execute
    final var result = testUnit.canStoreValueOfTypeOrSuperType(studentsField, ExtendedIterable.class);

    // verify
    assertThat(result).isTrue();
  }

  @Test
  void testCase_canStoreValueOfTypeOrSuperType_3a() throws NoSuchFieldException {
    // setup
    final var studentsField = Lecture.class.getField("students");
    final var testUnit = new FieldExaminer();

    // execute
    final var result = testUnit.canStoreValueOfTypeOrSuperType(studentsField, MutableMatrix.class);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_canStoreValueOfTypeOrSuperType_3b() throws NoSuchFieldException {
    // setup
    final var studentsField = Lecture.class.getField("students");
    final var testUnit = new FieldExaminer();

    // execute
    final var result = testUnit.canStoreValueOfTypeOrSuperType(studentsField, ArrayList.class);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_canStoreValueOfTypeOrSuperType_4a() throws NoSuchFieldException {
    // setup
    final var studentsField = Lecture.class.getField("students");
    final var testUnit = new FieldExaminer();

    // execute
    final var result = testUnit.canStoreValueOfTypeOrSuperType(studentsField, IMatrix.class);

    // verify
    assertThat(result).isFalse();
  }

  @Test
  void testCase_canStoreValueOfTypeOrSuperType_4b() throws NoSuchFieldException {
    // setup
    final var studentsField = Lecture.class.getField("students");
    final var testUnit = new FieldExaminer();

    // execute
    final var result = testUnit.canStoreValueOfTypeOrSuperType(studentsField, IArrayList.class);

    // verify
    assertThat(result).isFalse();
  }
}
