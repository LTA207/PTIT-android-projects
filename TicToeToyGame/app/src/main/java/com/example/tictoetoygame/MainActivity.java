package com.example.tictoetoygame;

import android.graphics.Color;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity{

    int winner = -1; // -1 no win, 0 draw, 1 player 1, 2 player 2
    int start = 0;
    Button btnPlayAgain, bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9;
    TextView txtShowResult;
    int activePlayer = 1; // 1 player 1, 2 player 2

    ArrayList<Integer> player1 = new ArrayList<>();
    ArrayList<Integer> player2 = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        anhXa();

        btnPlayAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(start == 1) {
                    PlayAgain();
                    start = 0;
                    btnPlayAgain.setText("Bắt đầu");
                } else {
                    start = 1;
                    btnPlayAgain.setText("Chơi lại");
                }

            }
        });
    }

    private void PlayAgain() {
        activePlayer = 1;
        player1.clear();
        player2.clear();
        winner = -1;
        txtShowResult.setText("");
        bt1.setText("");
        bt1.setBackgroundColor(Color.rgb(185,185,185));
        bt2.setText("");
        bt2.setBackgroundColor(Color.rgb(185,185,185));
        bt3.setText("");
        bt3.setBackgroundColor(Color.rgb(185,185,185));
        bt4.setText("");
        bt4.setBackgroundColor(Color.rgb(185,185,185));
        bt5.setText("");
        bt5.setBackgroundColor(Color.rgb(185,185,185));
        bt6.setText("");
        bt6.setBackgroundColor(Color.rgb(185,185,185));
        bt7.setText("");
        bt7.setBackgroundColor(Color.rgb(185,185,185));
        bt8.setText("");
        bt8.setBackgroundColor(Color.rgb(185,185,185));
        bt9.setText("");
        bt9.setBackgroundColor(Color.rgb(185,185,185));
        bt1.setEnabled(true);
        bt2.setEnabled(true);
        bt3.setEnabled(true);
        bt4.setEnabled(true);
        bt5.setEnabled(true);
        bt6.setEnabled(true);
        bt7.setEnabled(true);
        bt8.setEnabled(true);
        bt9.setEnabled(true);
    }

    void anhXa() {
        btnPlayAgain = findViewById(R.id.btPlayAgain);
        txtShowResult = findViewById(R.id.txtShowResult);
        bt1 = findViewById(R.id.bt1);
        bt2 = findViewById(R.id.bt2);
        bt3 = findViewById(R.id.bt3);
        bt4 = findViewById(R.id.bt4);
        bt5 = findViewById(R.id.bt5);
        bt6 = findViewById(R.id.bt6);
        bt7 = findViewById(R.id.bt7);
        bt8 = findViewById(R.id.bt8);
        bt9 = findViewById(R.id.bt9);
    }


    public void btclick(View view) {
        if(start == 1 && winner == -1) {
            Button btSelected = (Button) view;
            int selectedID = 0;
            switch (btSelected.getId()) {
                case R.id.bt1:
                    selectedID = 1;
                    break;
                case R.id.bt2:
                    selectedID = 2;
                    break;
                case R.id.bt3:
                    selectedID = 3;
                    break;
                case R.id.bt4:
                    selectedID = 4;
                    break;
                case R.id.bt5:
                    selectedID = 5;
                    break;
                case R.id.bt6:
                    selectedID = 6;
                    break;
                case R.id.bt7:
                    selectedID = 7;
                    break;
                case R.id.bt8:
                    selectedID = 8;
                    break;
                case R.id.bt9:
                    selectedID = 9;
                    break;
            }
            PlayGame(selectedID, btSelected);
        }
    }

    void CheckWinner() {
        // check player 1
        if (player1.contains(1) && player1.contains(2) && player1.contains(3)) {
            winner = 1;
        }
        if (player1.contains(4) && player1.contains(5) && player1.contains(6)) {
            winner = 1;
        }
        if (player1.contains(7) && player1.contains(8) && player1.contains(9)) {
            winner = 1;
        }
        if (player1.contains(1) && player1.contains(4) && player1.contains(7)) {
            winner = 1;
        }
        if (player1.contains(2) && player1.contains(5) && player1.contains(8)) {
            winner = 1;
        }
        if (player1.contains(3) && player1.contains(6) && player1.contains(9)) {
            winner = 1;
        }
        if (player1.contains(1) && player1.contains(5) && player1.contains(9)) {
            winner = 1;
        }
        if (player1.contains(3) && player1.contains(5) && player1.contains(7)) {
            winner = 1;
        }

        // check player 2
        if (player2.contains(1) && player2.contains(2) && player2.contains(3)) {
            winner = 2;
        }
        if (player2.contains(4) && player2.contains(5) && player2.contains(6)) {
            winner = 2;
        }
        if (player2.contains(7) && player2.contains(8) && player2.contains(9)) {
            winner = 2;
        }
        if (player2.contains(1) && player2.contains(4) && player2.contains(7)) {
            winner = 2;
        }
        if (player2.contains(2) && player2.contains(5) && player2.contains(8)) {
            winner = 2;
        }
        if (player2.contains(3) && player2.contains(6) && player2.contains(9)) {
            winner = 2;
        }
        if (player2.contains(1) && player2.contains(5) && player2.contains(9)) {
            winner = 2;
        }
        if (player2.contains(3) && player2.contains(5) && player2.contains(7)) {
            winner = 2;
        }
        if(winner == 1) {
            txtShowResult.setVisibility(View.VISIBLE);
            txtShowResult.setText("Người chơi 1 thắng");
        } else if(winner == 2) {
            txtShowResult.setVisibility(View.VISIBLE);
            txtShowResult.setText("Người chơi 2 thắng");
        } else if(player1.size() + player2.size() == 9) {
            txtShowResult.setVisibility(View.VISIBLE);
            txtShowResult.setText("Hòa");
        }
    }

    private void PlayGame(int selectedID, Button btSelected) {
        if(activePlayer == 1) {
            btSelected.setText("X");
            btSelected.setBackgroundColor(Color.GREEN);
            btSelected.setTextColor(Color.RED);
            player1.add(selectedID);
            activePlayer = 2;
        } else {
            btSelected.setText("O");
            btSelected.setBackgroundColor(Color.rgb(0, 0, 255));
            btSelected.setTextColor(Color.WHITE);
            player2.add(selectedID);
            activePlayer = 1;
        }
        btSelected.setEnabled(false);
        CheckWinner();
    }
}