package com.example.gaminghub;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class Mgtn2 extends AppCompatActivity {
    @SuppressLint("RestrictedApi")
    Button guessbtn, back_2;
    EditText userip;
    TextView hinttxt, scoretxt;
    static int randomNumber;
    int score = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mgtn2);
        hinttxt = findViewById(R.id.hinttxt);
        userip = findViewById(R.id.userip);
        guessbtn = findViewById(R.id.guessbtn);
        scoretxt = findViewById(R.id.scoretxt);
        back_2 = findViewById(R.id.backss);

        back_2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Mgtn2.this, MainActivity2.class);
                startActivity(intent);
            }
        });
        guessbtn.setText("Guess");
        // Generate the initial random number
        generateNewRandomNumber();

        // Set up the click listener for the guess button
         guessbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("Mgtn2", "Guess button clicked!");
                checkGuess();
            }
        });
    }

    private void generateNewRandomNumber() {
        Random random = new Random();
        randomNumber = random.nextInt(100);
    }

    private void checkGuess() {
        String guessString = userip.getText().toString();
        // Check if the user entered a number
        if (guessString.isEmpty()) {
            hinttxt.setText("Please enter a number !");
            return;
        }
        score++;
        scoretxt.setText(Integer.toString(score));
        int userGuess = Integer.parseInt(guessString);

        if (userGuess < 0 || userGuess > 99) {
            hinttxt.setText("The number is between 0 and 99. Try again!");
        } else if (userGuess > randomNumber) {
            hinttxt.setText("Your guess is too high! Try a lower number.");
        } else if (userGuess < randomNumber) {
            hinttxt.setText("Your guess is too low! Try a higher number.");
        } else {
            hinttxt.setText("Congratulations! You guessed the number " + randomNumber + "!");

            guessbtn.setText("Play Again");
            guessbtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    generateNewRandomNumber();
                    hinttxt.setText("I've picked a new number. Guess it!");
                    userip.setText("");
                    scoretxt.setText("0");
                    guessbtn.setText("Guess");
                    score=0;
                    // Reset the listener to the original one
                    guessbtn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            checkGuess();
                        }
                    });
                }
            });
        }
    }
}