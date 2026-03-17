package edu.ntnu.idatx2003.vab;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class DeckOfCards {

  private final List<PlayingCard> cards;
  private static final char[] SUITS = {'S', 'H', 'D', 'C'};

  public DeckOfCards() {
    this.cards = new ArrayList<>();

    for (char suit : SUITS) {
      for (int face = 1; face <= 13; face++) {
        cards.add(new PlayingCard(suit, face));
      }
    }
  }

  public List<PlayingCard> dealHand (int n) {
    if (n < 1 || n > 52) {
      throw new IllegalArgumentException("n must be between 1 and 52");
    }

    List<PlayingCard> shuffledCards = new ArrayList<>(cards);
    Collections.shuffle(shuffledCards);

    return new ArrayList<>(shuffledCards.subList(0, n));
  }

  public List<PlayingCard> getCards() {
    return new ArrayList<>(cards);
  }

  public int size() {
    return cards.size();
  }
}
