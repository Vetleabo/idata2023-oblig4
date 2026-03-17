package edu.ntnu.idatx2003.vab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PlayingCardTest {

  @Test
  void testValidCardCreation() {
    PlayingCard card = new PlayingCard('H', 5);

    assertEquals('H', card.getSuit());
    assertEquals(5, card.getFace());
  }

  @Test
  void testInvalidSuit() {
    assertThrows(IllegalArgumentException.class, () -> {
      new PlayingCard('X', 5);
    });
  }

  @Test
  void testInvalidFace() {
    assertThrows(IllegalArgumentException.class, () -> {
      new PlayingCard('H', 0);
    });
  }

  @Test
  void testGetAsString() {
    PlayingCard card = new PlayingCard('S', 12);
    assertEquals("S12", card.getAsString());
  }

  @Test
  void testEqualsSameCard() {
    PlayingCard c1 = new PlayingCard('D', 7);
    PlayingCard c2 = new PlayingCard('D', 7);

    assertEquals(c1, c2);
  }
}
