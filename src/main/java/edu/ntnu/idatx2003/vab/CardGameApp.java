package edu.ntnu.idatx2003.vab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CardGameApp extends Application {

  private final edu.ntnu.idatx2003.vab.DeckOfCards deck = new DeckOfCards();
  private List<PlayingCard> currentHand;

  private final Label handLabel = new Label("Hand: ");
  private final Label sumLabel = new Label("Sum: ");
  private final Label heartsLabel = new Label("Hearts: ");
  private final Label queenLabel = new Label("Queen of spades: ");
  private final Label flushLabel = new Label("Flush: ");

  @Override
  public void start(Stage stage) {
    Button dealButton = new Button("Deal hand");
    Button checkButton = new Button("Check hand");

    dealButton.setOnAction(e -> dealHand());
    checkButton.setOnAction(e -> checkHand());

    VBox root = new VBox(10);
    root.setPadding(new Insets(15));
    root.getChildren().addAll(
        dealButton,
        checkButton,
        handLabel,
        sumLabel,
        heartsLabel,
        queenLabel,
        flushLabel
    );

    Scene scene = new Scene(root, 400, 250);
    stage.setTitle("Card Game");
    stage.setScene(scene);
    stage.show();
  }

  private void dealHand() {
    currentHand = deck.dealHand(5);

    String handText = currentHand.stream()
        .map(PlayingCard::getAsString)
        .collect(Collectors.joining(" "));

    handLabel.setText("Hand: " + handText);
    sumLabel.setText("Sum: ");
    heartsLabel.setText("Hearts: ");
    queenLabel.setText("Queen of spades: ");
    flushLabel.setText("Flush: ");
  }

  private void checkHand() {
    if (currentHand == null || currentHand.isEmpty()) {
      handLabel.setText("Hand: No hand dealt");
      return;
    }

    int sum = currentHand.stream()
        .mapToInt(PlayingCard::getFace)
        .sum();

    String hearts = currentHand.stream()
        .filter(card -> card.getSuit() == 'H')
        .map(PlayingCard::getAsString)
        .collect(Collectors.joining(" "));

    if (hearts.isEmpty()) {
      hearts = "No Hearts";
    }

    boolean queenOfSpades = currentHand.stream()
        .anyMatch(card -> card.getSuit() == 'S' && card.getFace() == 12);

    Map<Character, Long> suitCount = currentHand.stream()
        .collect(Collectors.groupingBy(PlayingCard::getSuit, Collectors.counting()));

    boolean flush = suitCount.values().stream()
        .anyMatch(count -> count >= 5);

    sumLabel.setText("Sum: " + sum);
    heartsLabel.setText("Hearts: " + hearts);
    queenLabel.setText("Queen of spades: " + (queenOfSpades ? "Yes" : "No"));
    flushLabel.setText("Flush: " + (flush ? "Yes" : "No"));
  }

  public static void main(String[] args) {
    launch(args);
  }
}