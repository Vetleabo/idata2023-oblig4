package edu.ntnu.idatx2003.vab;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DeckOfCardsTest {

  @Test
  void testDeckSize() {
    DeckOfCards deck = new DeckOfCards();
    assertEquals(52, deck.size());
  }

  @Test
  void testDealHandSize() {
    DeckOfCards deck = new DeckOfCards();
    List<PlayingCard> hand = deck.dealHand(5);

    assertEquals(5, hand.size());
  }

  @Test
  void testDealHandInvalidLow() {
    DeckOfCards deck = new DeckOfCards();
    assertThrows(IllegalArgumentException.class, () -> deck.dealHand(0));
  }
}
