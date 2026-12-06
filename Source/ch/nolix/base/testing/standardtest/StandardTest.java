/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.base.testing.standardtest;

import java.util.Optional;

import ch.nolix.base.validation.multi.MultiDoubleMediator;
import ch.nolix.base.validation.multi.MultiLongMediator;
import ch.nolix.base.validation.object.IterableMediator;
import ch.nolix.base.validation.object.ObjectMediator;
import ch.nolix.base.validation.object.OptionalMediator;
import ch.nolix.base.validation.object.StringMediator;
import ch.nolix.base.validation.primitive.BooleanMediator;
import ch.nolix.base.validation.primitive.ByteMediator;
import ch.nolix.base.validation.primitive.DoubleMediator;
import ch.nolix.base.validation.primitive.LongMediator;
import ch.nolix.baseapi.testing.standardtest.IClosureMediator;
import ch.nolix.baseapi.validation.multi.IMultiDoubleMediator;
import ch.nolix.baseapi.validation.multi.IMultiLongMediator;
import ch.nolix.baseapi.validation.object.IIterableMediator;
import ch.nolix.baseapi.validation.object.IObjectMediator;
import ch.nolix.baseapi.validation.object.IOptionalMediator;
import ch.nolix.baseapi.validation.object.IStringMediator;
import ch.nolix.baseapi.validation.primitive.IBooleanMediator;
import ch.nolix.baseapi.validation.primitive.IByteMediator;
import ch.nolix.baseapi.validation.primitive.IDoubleMediator;
import ch.nolix.baseapi.validation.primitive.ILongMediator;

/**
 * @author Silvan Wyss
 */
public abstract class StandardTest { // NOSONAR: StandardTest does not have abstract methods.
  /**
   * @param argument
   * @return a new {@link BooleanMediator} for the given argument
   */
  protected static final IBooleanMediator expect(final boolean argument) {
    return BooleanMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @return a new {@link ByteMediator} for the given argument
   */
  protected static final IByteMediator expect(final byte argument) {
    return ByteMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @return a new double mediator that belongs to this test and is for the given
   *         argument
   */
  protected static final IDoubleMediator expect(final double argument) {
    return DoubleMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @return a new double mediator that belongs to this test and is for the given
   *         argument
   */
  protected static final IDoubleMediator expect(final Double argument) {
    return DoubleMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @return a new long mediator that belongs to this test and is for the given
   *         argument
   */
  protected static final ILongMediator expect(final int argument) {
    return LongMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @return a new long mediator that belongs to this test and is for the given
   *         argument
   */
  protected static final ILongMediator expect(final Integer argument) {
    return LongMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @param <E>      the type of the elements of the given argument
   * @return a new {@link IterableMediator} for the given argument
   */
  protected static final <E> IIterableMediator<E> expect(final Iterable<E> argument) {
    return IterableMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @return a new long mediator that belongs to this test and is for the given
   *         argument
   */
  protected static final ILongMediator expect(final long argument) {
    return LongMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @return a new long mediator that belongs to this test and is for the given
   *         argument
   */
  protected static final ILongMediator expect(final Long argument) {
    return LongMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @param <T>      the type of the element of the given {@link Optional}
   *                 argument
   * @return a new {@link OptionalMediator} for the given argument
   */
  protected static final <T> IOptionalMediator expect(
    final Optional<T> argument // NOSONAR: An Optional is the argument of an OptionalMediator.
  ) {
    return OptionalMediator.forArgumentAndArgumentName(argument, Optional.class.getSimpleName());
  }

  /**
   * @param argument
   * @param <A>      the type of the given argument
   * @return a new {@link ObjectMediator} for the given argument
   */
  protected static final <A> IObjectMediator<A> expect(final A argument) {
    return ObjectMediator.forArgument(argument);
  }

  /**
   * @param argument
   * @return a new string mediator that belongs to this nolix test and has the
   *         given argument
   */
  protected static final IStringMediator expect(final String argument) {
    return StringMediator.forArgument(argument);
  }

  /**
   * @param closure
   * @return a new closure mediator that belongs for the given closure
   */
  protected static final IClosureMediator expectRunning(final Runnable closure) {
    return ClosureMediator.forClosure(closure);
  }

  /**
   * @param arguments
   * @return a new multi double mediator that belongs to this test and is for the
   *         given arguments
   */
  protected static final IMultiDoubleMediator expectTheDoubles(final double... arguments) {
    return MultiDoubleMediator.forArguments(arguments);
  }

  /**
   * @param arguments
   * @return a new multi double mediator that belongs to this test and is for the
   *         given arguments
   */
  protected static final IMultiDoubleMediator expectTheDoubles(final Iterable<Double> arguments) {
    return MultiDoubleMediator.forArguments(arguments);
  }

  /**
   * @param ints
   * @return a new {@link MultiLongMediator} for the given ints
   * @throws RuntimeException if the given ints is null
   */
  protected static final IMultiLongMediator expectTheInts(final int... ints) {
    return MultiLongMediator.forArguments(ints);
  }

  /**
   * @param longs
   * @return a new {@link MultiLongMediator} for the given longs
   * @throws RuntimeException if the given longs is null
   */
  protected static final IMultiLongMediator expectTheLongs(final Iterable<Long> longs) {
    return MultiLongMediator.forArguments(longs);
  }

  /**
   * @param arguments
   * @return a new {@link MultiLongMediator} for the given arguments
   */
  protected static final IMultiLongMediator expectTheLongs(final long... arguments) {
    return MultiLongMediator.forArguments(arguments);
  }
}
