/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.system.math.fractal;

import java.math.BigDecimal;
import java.util.function.Function;
import java.util.function.IntFunction;

import ch.nolix.base.validation.validator.Validator;
import ch.nolix.system.graphic.color.Color;
import ch.nolix.system.graphic.color.X11ColorCatalog;
import ch.nolix.system.graphic.image.MutableImage;
import ch.nolix.systemapi.graphic.color.IColor;
import ch.nolix.systemapi.math.bigdecimalmath.IClosedInterval;
import ch.nolix.systemapi.math.bigdecimalmath.IComplexNumber;
import ch.nolix.systemapi.math.bigdecimalmath.ISequence;
import ch.nolix.systemapi.math.fractal.IFractal;

/**
 * @author Silvan Wyss
 */
public final class Fractal implements IFractal {
  public static final Color CONVERGENCE_COLOR = X11ColorCatalog.BLACK;

  private final IClosedInterval realComponentInterval;

  private final IClosedInterval imaginaryComponentInterval;

  private final int widthInPixel;

  private final int heightInPixel;

  private final Function<IComplexNumber, ISequence<IComplexNumber>> sequenceCreator;

  private final BigDecimal sequencesMinDivergenceMagnitude;

  private final int sequencesMaxIterationCount;

  private final IntFunction<IColor> colorFunction;

  private final int decimalPlaces;

  /**
   * Creates a new {@link Fractal} with the given realComponentInterval,
   * imaginaryComponentInterval, widthInPixel, heightInPixel, sequenceCreator,
   * sequencesMinDivergenceMagnitude, sequencesMaxIterationCount, colorFunction
   * and decimalPlaces.
   * 
   * @param realComponentInterval
   * @param imaginaryComponentInterval
   * @param widthInPixel
   * @param heightInPixel
   * @param sequenceCreator
   * @param sequencesMinDivergenceMagnitude
   * @param sequencesMaxIterationCount
   * @param colorFunction
   * @param decimalPlaces
   */
  private Fractal( // NOSONAR: A Fractal has many parameters.
    final IClosedInterval realComponentInterval,
    final IClosedInterval imaginaryComponentInterval,
    final int widthInPixel,
    final int heightInPixel,
    final Function<IComplexNumber, ISequence<IComplexNumber>> sequenceCreator,
    final BigDecimal sequencesMinDivergenceMagnitude,
    final int sequencesMaxIterationCount,
    final IntFunction<IColor> colorFunction,
    final int decimalPlaces) {
    Validator
      .assertThat(realComponentInterval)
      .thatIsNamed("real component interval")
      .isNotNull();

    Validator
      .assertThat(imaginaryComponentInterval)
      .thatIsNamed("imaginary component interval")
      .isNotNull();

    Validator
      .assertThat(widthInPixel)
      .thatIsNamed("width in pixel")
      .isPositive();

    Validator
      .assertThat(heightInPixel)
      .thatIsNamed("height in pixel")
      .isPositive();

    Validator
      .assertThat(sequenceCreator)
      .thatIsNamed("sequence creator")
      .isNotNull();

    Validator
      .assertThat(sequencesMinDivergenceMagnitude)
      .thatIsNamed("sequences min divergence magnitude")
      .isPositive();

    Validator
      .assertThat(sequencesMaxIterationCount)
      .thatIsNamed("sequences max iteration count")
      .isPositive();

    Validator
      .assertThat(colorFunction)
      .thatIsNamed("color function")
      .isNotNull();

    Validator
      .assertThat(decimalPlaces)
      .thatIsNamed("big decimal scale")
      .isPositive();

    this.imaginaryComponentInterval = imaginaryComponentInterval.withDecimalPlaceCount(decimalPlaces);
    this.realComponentInterval = realComponentInterval.withDecimalPlaceCount(decimalPlaces);
    this.widthInPixel = widthInPixel;
    this.heightInPixel = heightInPixel;
    this.sequenceCreator = sequenceCreator;
    this.sequencesMinDivergenceMagnitude = sequencesMinDivergenceMagnitude.setScale(decimalPlaces);
    this.sequencesMaxIterationCount = sequencesMaxIterationCount;
    this.colorFunction = colorFunction;
    this.decimalPlaces = decimalPlaces;
  }

  /**
   * @param realComponentInterval
   * @param imaginaryComponentInterval
   * @param widthInPixel
   * @param heightInPixel
   * @param sequenceCreator
   * @param sequencesMinDivergenceMagnitude
   * @param sequencesMaxIterationCount
   * @param colorFunction
   * @param decimalPlaces
   * @return a new {@link Fractal} with the given parameters
   */
  public static Fractal withParams( // NOSONAR: A Fractal has many parameters.
    final IClosedInterval realComponentInterval,
    final IClosedInterval imaginaryComponentInterval,
    final int widthInPixel,
    final int heightInPixel,
    final Function<IComplexNumber, ISequence<IComplexNumber>> sequenceCreator,
    final BigDecimal sequencesMinDivergenceMagnitude,
    final int sequencesMaxIterationCount,
    final IntFunction<IColor> colorFunction,
    final int decimalPlaces) {
    return //
    new Fractal(
      realComponentInterval,
      imaginaryComponentInterval,
      widthInPixel,
      heightInPixel, sequenceCreator,
      sequencesMinDivergenceMagnitude,
      sequencesMaxIterationCount,
      colorFunction,
      decimalPlaces);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ISequence<IComplexNumber> createSequenceFor(final IComplexNumber complexNumber) {
    return sequenceCreator.apply(complexNumber);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IColor getColorForIterationCountWhereValueMagnitudeExceedsMaxMagnitude(final int iterationCount) {
    if (iterationCount == -1) {
      return CONVERGENCE_COLOR;
    }

    return colorFunction.apply(iterationCount);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getDecimalPlaces() {
    return decimalPlaces;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getHeightInPixel() {
    return heightInPixel;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IClosedInterval getImaginaryComponentInterval() {
    return imaginaryComponentInterval;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getMaxIterationCount() {
    return sequencesMaxIterationCount;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public BigDecimal getMinMagnitudeForDivergence() {
    return sequencesMinDivergenceMagnitude;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IClosedInterval getRealComponentInterval() {
    return realComponentInterval;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getWidthInPixel() {
    return widthInPixel;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ImageGenerator startImageGeneration() {
    return ImageGenerator.forFractal(this);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public MutableImage toImage() {
    final var imageBuilder = startImageGeneration();
    imageBuilder.waitUntilIsFinishedSuccessfully();

    return imageBuilder.getStoredImage();
  }
}
