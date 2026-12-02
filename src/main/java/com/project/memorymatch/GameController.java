package com.project.memorymatch;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.util.Duration;

import java.util.Arrays;
import java.util.Collections;

public class GameController {

    @FXML private Label scoreLabel;
    @FXML private Label messageLabel;

    @FXML private Button card1;
    @FXML private Button card2;
    @FXML private Button card3;
    @FXML private Button card4;
    @FXML private Button card5;
    @FXML private Button card6;
    @FXML private Button card7;
    @FXML private Button card8;
    @FXML private Button card9;
    @FXML private Button card10;
    @FXML private Button card11;
    @FXML private Button card12;

    private static final int TOTAL_PAIRS = 6;

    private Button[] cards;
    private final String[] numbers = {
            "1", "1", "2", "2", "3", "3",
            "4", "4", "5", "5", "6", "6"
    };

    private Button firstCard;
    private Button secondCard;
    private int score;

    private final PauseTransition hideTimer =
            new PauseTransition(Duration.seconds(1));

    @FXML
    private void initialize() {

        cards = new Button[] {
                card1, card2, card3, card4, card5, card6,
                card7, card8, card9, card10, card11, card12
        };

        for (int i = 0; i < cards.length; i++) {
            int cardIndex = i;
            cards[i].setOnAction(event -> pickCard(cardIndex));
        }

        hideTimer.setOnFinished(event -> hideCards());
        restartGame();
    }

    @FXML
    private void restartGame() {
        hideTimer.stop();
        clearPicks();
        score = 0;

        Collections.shuffle(Arrays.asList(numbers));

        for (Button card : cards) {
            card.setText("?");
            card.setStyle("");
            card.setDisable(false);
        }

        showScore();
        messageLabel.setText("Pick a card.");
    }

    private void pickCard(int cardIndex) {
        Button clickedCard = cards[cardIndex];

        if (secondCard != null || clickedCard == firstCard) {
            return;
        }

        clickedCard.setText(numbers[cardIndex]);

        if (firstCard == null) {
            firstCard = clickedCard;
            messageLabel.setText("Pick another card.");
            return;
        }

        secondCard = clickedCard;

        if (firstCard.getText().equals(secondCard.getText())) {
            keepMatch();
        } else {
            messageLabel.setText("No match. Watch the cards.");
            hideTimer.playFromStart();
        }
    }

    private void keepMatch() {
        String greenStyle = "-fx-background-color: #b7e4c7;"
                + " -fx-text-fill: #173b29; -fx-opacity: 1;";

        firstCard.setStyle(greenStyle);
        secondCard.setStyle(greenStyle);
        firstCard.setDisable(true);
        secondCard.setDisable(true);

        score++;
        showScore();
        clearPicks();

        if (score == TOTAL_PAIRS) {
            messageLabel.setText("Found All Pairs");
        } else {
            messageLabel.setText("Match Pick New Card");
        }
    }

    private void hideCards() {
        firstCard.setText("?");
        secondCard.setText("?");
        clearPicks();
        messageLabel.setText("Pick a card.");
    }

    private void clearPicks() {
        firstCard = null;
        secondCard = null;
    }

    private void showScore() {
        scoreLabel.setText("Score: " + score + " / " + TOTAL_PAIRS);
    }
}