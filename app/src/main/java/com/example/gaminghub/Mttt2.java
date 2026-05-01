package com.example.gaminghub;

import static androidx.core.content.ContextCompat.startActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class Mttt2 extends AppCompatActivity {
    ConstraintLayout box1, box2, box3, box4, box5, box6, box7, box8, box9;
    ImageView ximg1, ximg2, ximg3, ximg4, ximg5, ximg6, ximg7, ximg8, ximg9, oimg1, oimg2, oimg3, oimg4, oimg5, oimg6, oimg7, oimg8, oimg9,
            winline1, winline2, winline3, winline4, winline5, winline6, winline7, winline8,
            xdrawimg, xloseimg, xwinimg, odrawimg, oloseimg, owinimg;
    Button abackbtn, aplayagainbtn, aresetbtn,  bbackbtn, bplayagainbtn, bresetbtn;
    TextView axscore, aoscore, adraw, bxscore, boscore, bdraw, xhint, ohint;
    int[] arr = {2, 2, 2, 2, 2, 2, 2, 2, 2}; // 2 = empty, 0 = o, 1 = x, -1 = inActive
    boolean xPlayer = true;
    boolean oPlayer = false;
    boolean gameInitiatingXPlayer = true;
    int movesCount = 0, xScore = 0, oScore = 0, draw = 0;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mttt2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        box1 = findViewById(R.id.box1);
        box2 = findViewById(R.id.box2);
        box3 = findViewById(R.id.box3);
        box4 = findViewById(R.id.box4);
        box5 = findViewById(R.id.box5);
        box6 = findViewById(R.id.box6);
        box7 = findViewById(R.id.box7);
        box8 = findViewById(R.id.box8);
        box9 = findViewById(R.id.box9);
        ximg1 = findViewById(R.id.ximg1);
        ximg2 = findViewById(R.id.ximg2);
        ximg3 = findViewById(R.id.ximg3);
        ximg4 = findViewById(R.id.ximg4);
        ximg5 = findViewById(R.id.ximg5);
        ximg6 = findViewById(R.id.ximg6);
        ximg7 = findViewById(R.id.ximg7);
        ximg8 = findViewById(R.id.ximg8);
        ximg9 = findViewById(R.id.ximg9);
        oimg1 = findViewById(R.id.oimg1);
        oimg2 = findViewById(R.id.oimg2);
        oimg3 = findViewById(R.id.oimg3);
        oimg4 = findViewById(R.id.oimg4);
        oimg5 = findViewById(R.id.oimg5);
        oimg6 = findViewById(R.id.oimg6);
        oimg7 = findViewById(R.id.oimg7);
        oimg8 = findViewById(R.id.oimg8);
        oimg9 = findViewById(R.id.oimg9);
        abackbtn = findViewById(R.id.abackbtn);
        aplayagainbtn = findViewById(R.id.aplayagainbtn);
        aresetbtn = findViewById(R.id.aresetbtn);
        bbackbtn = findViewById(R.id.bbackbtn);
        bplayagainbtn = findViewById(R.id.bplayagainbtn);
        bresetbtn = findViewById(R.id.bresetbtn);
        axscore = findViewById(R.id.axscore);
        aoscore = findViewById(R.id.aoscore);
        adraw = findViewById(R.id.adraw);
        bxscore = findViewById(R.id.bxscore);
        boscore = findViewById(R.id.boscore);
        bdraw = findViewById(R.id.bdraw);
        winline1 = findViewById(R.id.winline1);
        winline2 = findViewById(R.id.winline2);
        winline3 = findViewById(R.id.winline3);
        winline4 = findViewById(R.id.winline4);
        winline5 = findViewById(R.id.winline5);
        winline6 = findViewById(R.id.winline6);
        winline7 = findViewById(R.id.winline7);
        winline8 = findViewById(R.id.winline8);
        xdrawimg = findViewById(R.id.xdrawimg);
        xloseimg = findViewById(R.id.xloseimg);
        xwinimg = findViewById(R.id.xwinimg);
        odrawimg = findViewById(R.id.odrawimg);
        oloseimg = findViewById(R.id.oloseimg);
        owinimg = findViewById(R.id.owinimg);
        xhint = findViewById(R.id.xhint);
        ohint = findViewById(R.id.ohint);

        xhint.setText("( X )\n Your Turn");

        box1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[0] == 2) {
                    if(xPlayer) {
                        ximg1.setVisibility(View.VISIBLE);
                        xPassNextPlayer(0);
                    } else {
                        oimg1.setVisibility(View.VISIBLE);
                        oPassNextPlayer(0);
                    }
                }
            }
        });

        box2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[1] == 2) {
                    if(xPlayer) {
                        ximg2.setVisibility(View.VISIBLE);
                        xPassNextPlayer(1);
                    } else {
                        oimg2.setVisibility(View.VISIBLE);
                        oPassNextPlayer(1);
                    }
                }
            }
        });

        box3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[2] == 2) {
                    if(xPlayer) {
                        ximg3.setVisibility(View.VISIBLE);
                        xPassNextPlayer(2);
                    } else {
                        oimg3.setVisibility(View.VISIBLE);
                        oPassNextPlayer(2);
                    }
                }
            }
        });

        box4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[3] == 2) {
                    if(xPlayer) {
                        ximg4.setVisibility(View.VISIBLE);
                        xPassNextPlayer(3);
                    } else {
                        oimg4.setVisibility(View.VISIBLE);
                        oPassNextPlayer(3);
                    }
                }
            }
        });

        box5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[4] == 2) {
                    if(xPlayer) {
                        ximg5.setVisibility(View.VISIBLE);
                        xPassNextPlayer(4);
                    } else {
                        oimg5.setVisibility(View.VISIBLE);
                        oPassNextPlayer(4);
                    }
                }
            }
        });

        box6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[5] == 2) {
                    if(xPlayer) {
                        ximg6.setVisibility(View.VISIBLE);
                        xPassNextPlayer(5);
                    } else {
                        oimg6.setVisibility(View.VISIBLE);
                        oPassNextPlayer(5);
                    }
                }
            }
        });

        box7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[6] == 2) {
                    if(xPlayer) {
                        ximg7.setVisibility(View.VISIBLE);
                        xPassNextPlayer(6);
                    } else {
                        oimg7.setVisibility(View.VISIBLE);
                        oPassNextPlayer(6);
                    }
                }
            }
        });

        box8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[7] == 2) {
                    if(xPlayer) {
                        ximg8.setVisibility(View.VISIBLE);
                        xPassNextPlayer(7);
                    } else {
                        oimg8.setVisibility(View.VISIBLE);
                        oPassNextPlayer(7);
                    }
                }
            }
        });

        box9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(arr[8] == 2) {
                    if(xPlayer) {
                        ximg9.setVisibility(View.VISIBLE);
                        xPassNextPlayer(8);
                    } else {
                        oimg9.setVisibility(View.VISIBLE);
                        oPassNextPlayer(8);
                    }
                }
            }
        });

        abackbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Mttt2.this, MainActivity2.class);
                startActivity(intent);
            }
        });

        bbackbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Mttt2.this, MainActivity2.class);
                startActivity(intent);
            }
        });

        aplayagainbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                flipMove();
                reset();
            }
        });

        bplayagainbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                flipMove();
                reset();
            }
        });

        aresetbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reset();
                resetScorecard();
                flipMove();
            }
        });
        bresetbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reset();
                resetScorecard();
                flipMove();
            }
        });
    }

    public void checkWinner() {
        if(arr[0] == arr[1] && arr[1] == arr[2] && arr[0] != 2) {
            winline1.setVisibility(View.VISIBLE);
            updateScorecard(arr[0]);
        } else if(arr[3] == arr[4] && arr[4] == arr[5] && arr[3] != 2) {
            winline2.setVisibility(View.VISIBLE);
            updateScorecard(arr[3]);
        } else if(arr[6] == arr[7] && arr[7] == arr[8] && arr[6] != 2) {
            winline3.setVisibility(View.VISIBLE);
            updateScorecard(arr[6]);
        } else if(arr[0] == arr[3] && arr[3] == arr[6] && arr[0] != 2) {
            winline4.setVisibility(View.VISIBLE);
            updateScorecard(arr[0]);
        } else if(arr[1] == arr[4] && arr[4] == arr[7] && arr[1] != 2) {
            winline5.setVisibility(View.VISIBLE);
            updateScorecard(arr[1]);
        } else if(arr[2] == arr[5] && arr[5] == arr[8] && arr[2] != 2) {
            winline6.setVisibility(View.VISIBLE);
            updateScorecard(arr[2]);
        } else if(arr[0] == arr[4] && arr[4] == arr[8] && arr[0] != 2) {
            winline7.setVisibility(View.VISIBLE);
            updateScorecard(arr[0]);
        } else if(arr[2] == arr[4] && arr[4] == arr[6] && arr[2] != 2) {
            winline8.setVisibility(View.VISIBLE);
            updateScorecard(arr[2]);
        } else if (movesCount == 9) {
            updateScorecard(2);
        }
    }

    public void updateScorecard(int n) {
        for(int i = 0; i < arr.length; i++) {
            arr[i] = -1;
        }
        if(n == 0) {
            oScore++;
            owinimg.setVisibility(View.VISIBLE);
            xloseimg.setVisibility(View.VISIBLE);
            aoscore.setText(String.valueOf(oScore));
            boscore.setText(String.valueOf(oScore));
            playAgain();
        } else if(n == 1) {
            xScore++;
            xwinimg.setVisibility(View.VISIBLE);
            oloseimg.setVisibility(View.VISIBLE);
            axscore.setText(String.valueOf(xScore));
            bxscore.setText(String.valueOf(xScore));
            playAgain();
        } else {
            draw++;
            xdrawimg.setVisibility(View.VISIBLE);
            odrawimg.setVisibility(View.VISIBLE);
            adraw.setText(Integer.toString(draw));
            bdraw.setText(Integer.toString(draw));
            playAgain();
        }
    }

    public void playAgain() {
        aplayagainbtn.setVisibility(View.VISIBLE);
        bplayagainbtn.setVisibility(View.VISIBLE);
    }


    public void reset() {
        oimg1.setVisibility(View.GONE);
        oimg2.setVisibility(View.GONE);
        oimg3.setVisibility(View.GONE);
        oimg4.setVisibility(View.GONE);
        oimg5.setVisibility(View.GONE);
        oimg6.setVisibility(View.GONE);
        oimg7.setVisibility(View.GONE);
        oimg8.setVisibility(View.GONE);
        oimg9.setVisibility(View.GONE);
        ximg1.setVisibility(View.GONE);
        ximg2.setVisibility(View.GONE);
        ximg3.setVisibility(View.GONE);
        ximg4.setVisibility(View.GONE);
        ximg5.setVisibility(View.GONE);
        ximg6.setVisibility(View.GONE);
        ximg7.setVisibility(View.GONE);
        ximg8.setVisibility(View.GONE);
        ximg9.setVisibility(View.GONE);
        winline1.setVisibility(View.GONE);
        winline2.setVisibility(View.GONE);
        winline3.setVisibility(View.GONE);
        winline4.setVisibility(View.GONE);
        winline5.setVisibility(View.GONE);
        winline6.setVisibility(View.GONE);
        winline7.setVisibility(View.GONE);
        winline8.setVisibility(View.GONE);
        xdrawimg.setVisibility(View.GONE);
        xloseimg.setVisibility(View.GONE);
        xwinimg.setVisibility(View.GONE);
        odrawimg.setVisibility(View.GONE);
        oloseimg.setVisibility(View.GONE);
        owinimg.setVisibility(View.GONE);
        aplayagainbtn.setVisibility(View.GONE);
        bplayagainbtn.setVisibility(View.GONE);
        movesCount = 0;
        for(int i = 0; i < arr.length; i++) {
            arr[i] = 2;
        }
    }

    public void resetScorecard() {
        xScore = 0;
        oScore = 0;
        draw = 0;
        axscore.setText("0");
        bxscore.setText("0");
        aoscore.setText("0");
        boscore.setText("0");
        adraw.setText("0");
        bdraw.setText("0");
    }

    public void xPassNextPlayer(int n) {
        xPlayer = false;
        oPlayer = true;
        arr[n] = 1;
        movesCount++;
        if(movesCount > 4) {
            checkWinner();
        }
        xhint.setText("");
        ohint.setText("( O )\n Your Turn");
    }

    public void oPassNextPlayer(int n) {
        xPlayer = true;
        oPlayer = false;
        arr[n] = 0;
        movesCount++;
        if(movesCount > 4) {
            checkWinner();
        }
        xhint.setText("( X )\n Your Turn");
        ohint.setText("");
    }

    public void flipMove() {
        if(gameInitiatingXPlayer) {
            xhint.setText("");
            ohint.setText("( O )\n Your Turn");
            xPlayer = false;
            oPlayer = true;
            gameInitiatingXPlayer = false;
        } else {
            xhint.setText("( X )\n Your Turn");
            ohint.setText("");
            xPlayer = true;
            oPlayer = false;
            gameInitiatingXPlayer = true;
        }
    }
}