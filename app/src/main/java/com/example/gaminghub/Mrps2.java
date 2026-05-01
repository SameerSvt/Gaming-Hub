package com.example.gaminghub;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;


public class Mrps2 extends AppCompatActivity {
    ImageView rbtn, pbtn, sbtn, ryimg, pyimg, syimg, rbimg, pbimg, sbimg, ylose, ywin;
    Button playagainbtn, resetbtn, backbtn;
    TextView yscore, bscore, hinttxtrps, bottxt, youttxt;
    boolean gameActive = true;
    int playerChoice, ys = 0, bs = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mrps2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        rbtn = findViewById(R.id.rbtn);
        pbtn = findViewById(R.id.pbtn);
        sbtn = findViewById(R.id.sbtn);
        ryimg = findViewById(R.id.ryimg);
        pyimg = findViewById(R.id.pyimg);
        syimg = findViewById(R.id.syimg);
        rbimg = findViewById(R.id.rbimg);
        pbimg = findViewById(R.id.pbimg);
        sbimg = findViewById(R.id.sbimg);
        ylose = findViewById(R.id.ylose);
        ywin = findViewById(R.id.ywin);
        playagainbtn = findViewById(R.id.playagainbtn);
        resetbtn = findViewById(R.id.resetbtn);
        backbtn = findViewById(R.id.backbtn);
        hinttxtrps = findViewById(R.id.hinttxtrps);
        yscore = findViewById(R.id.yscore);
        bscore = findViewById(R.id.bscore);
        bottxt = findViewById(R.id.bottxt);
        youttxt = findViewById(R.id.youtxt);

        hinttxtrps.setText("Choose\nROCK | PAPER | SCISSORS");


        rbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameActive) {
                    removetxt();
                    ryimg.setVisibility(View.VISIBLE);
                    gameActive = false;
                    playerChoice = 0;
                    int botChoice = botPlayer();
                    hintTxt(playerChoice, botChoice);
                }
            }
        });
        pbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameActive) {
                    removetxt();
                    pyimg.setVisibility(View.VISIBLE);
                    gameActive = false;
                    playerChoice = 1;
                    int botChoice = botPlayer();
                    hintTxt(playerChoice, botChoice);
                }
            }
        });
        sbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(gameActive) {
                    removetxt();
                    syimg.setVisibility(View.VISIBLE);
                    gameActive = false;
                    playerChoice = 2;
                    int botChoice = botPlayer();
                    hintTxt(playerChoice, botChoice);
                }
            }
        });
        playagainbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageSet();
            }
        });
        resetbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ys = 0;
                yscore.setText(Integer.toString(ys));
                bs = 0;
                bscore.setText(Integer.toString(bs));
                imageSet();
            }
        });
        backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Mrps2.this, MainActivity2.class);
                startActivity(intent);
            }
        });
    }

    public int botPlayer() {
        Random random = new Random();
        int botChoice = random.nextInt(3);
        if(botChoice == 0) {
            rbimg.setVisibility(View.VISIBLE);
            return botChoice;
        } else if(botChoice == 1) {
            pbimg.setVisibility(View.VISIBLE);
            return botChoice;
        } else {
            sbimg.setVisibility(View.VISIBLE);
            return botChoice;
        }
    }

    public void hintTxt(int playerChoice, int botChoice) {
        if(playerChoice == botChoice) {
            hinttxtrps.setText("DRAW");
        } else if (playerChoice == 0 && botChoice == 2 || playerChoice == 1 && botChoice == 0 || playerChoice == 2 && botChoice == 1) {
            hinttxtrps.setText("");
            ywin.setVisibility(View.VISIBLE);
            ys++;
            yscore.setText(Integer.toString(ys));
        } else {
            hinttxtrps.setText("");
            ylose.setVisibility(View.VISIBLE);
            bs++;
            bscore.setText(Integer.toString(bs));
        }
    }

    public void removetxt() {
        bottxt.setText("");
        youttxt.setText("");
    }

    public void imageSet() {
        ryimg.setVisibility(View.GONE);
        pyimg.setVisibility(View.GONE);
        syimg.setVisibility(View.GONE);
        rbimg.setVisibility(View.GONE);
        pbimg.setVisibility(View.GONE);
        sbimg.setVisibility(View.GONE);
        ywin.setVisibility(View.GONE);
        ylose.setVisibility(View.GONE);
        bottxt.setText("Bot");
        youttxt.setText("You");

        hinttxtrps.setText("Choose\nROCK | PAPER | SCISSORS");
        gameActive = true;
    }
}