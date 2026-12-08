/*
 * Copyright © by Silvan Wyss. All rights reserved.
 */
package ch.nolix.templatetest.graphic.texture;

import static ch.nolix.base.validation.validator.Validator.assertThat;

import org.junit.jupiter.api.Test;

import ch.nolix.base.reflection.reflectiontool.ReflectionTool;
import ch.nolix.system.graphic.image.ImmutableImage;
import ch.nolix.systemapi.graphic.image.Image;
import ch.nolix.template.graphic.texture.TextureCatalog;

/**
 * @author Silvan Wyss
 */
final class TextureCatalogTest {
  @Test
  void testCase_constantsOfTextureCatalog() {
    // verify
    final var textures = ReflectionTool.getStoredPublicStaticFieldValuesOfClass(TextureCatalog.class);

    for (final var t : textures) {
      assertThat(t).isOfType(ImmutableImage.class);

      final var texture = (Image) t;

      assertThat(texture.getWidth()).isEqualTo(16);
      assertThat(texture.getHeight()).isEqualTo(16);

      for (final var p : texture.getPixels()) {
        assertThat(p.hasFullAlphaValue());
      }
    }
  }
}
