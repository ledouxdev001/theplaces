package com.hogo.places.srvc.core.utils;

import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StringCleanUpUtilsTest implements WithAssertions {

   private StringCleanUpUtils stringCleanUpUtils;

   @BeforeEach
   public void setUp() {
      stringCleanUpUtils = new StringCleanUpUtils();
   }

   @Test
   public void testNullValue() {

      String result = stringCleanUpUtils.clean(null);

      assertThat(result).isNull();
   }

   @Test
   public void testEmptyString() {

      String result = stringCleanUpUtils.clean("");

      assertThat(result).isBlank();
   }

   @Test
   public void testTrailingSpace() {
      String value = " / ";

      String result = stringCleanUpUtils.clean(value);

      assertThat(result).isEqualTo("/");
   }

   @Test
   public void testTrailingSpaceAndSpaceBetween() {
      String value = " note 1 ";

      String result = stringCleanUpUtils.clean(value);

      assertThat(result).isEqualTo("note 1");
   }

   @Test
   public void testTab() {
      String value = "\t/\t";

      String result = stringCleanUpUtils.clean(value);

      assertThat(result).isEqualTo("/");
   }

   @Test
   public void testCariageReturn() {
      String value = "\r/\r";

      String result = stringCleanUpUtils.clean(value);

      assertThat(result).isEqualTo("/");
   }

   @Test
   public void testNewLine() {
      String value = "\n/\n";

      String result = stringCleanUpUtils.clean(value);

      assertThat(result).isEqualTo("/");
   }

   @Test
   public void testBackspace() {
      String value = "\b/\b";

      String result = stringCleanUpUtils.clean(value);

      assertThat(result).isEqualTo("/");
   }
}
