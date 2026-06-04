package com.example.battlebots;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText editName, editType, editPower, editHealth;
    Button buttonAdd, buttonShow, buttonBattle;
    TextView textOutput;
    ImageView imageBot;

    //Now for the DB
    BotDatabaseHelper dbHelper;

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

        //For the DB
        dbHelper = new BotDatabaseHelper(this);

        //For the UI
        editName = findViewById(R.id.editName);
        editType = findViewById(R.id.editType);
        editPower = findViewById(R.id.editPower);
        editHealth = findViewById(R.id.editHealth);

        buttonAdd = findViewById(R.id.buttonAdd);
        buttonShow = findViewById(R.id.buttonShow);
        buttonBattle = findViewById(R.id.buttonBattle);

        textOutput = findViewById(R.id.textOutput);
        imageBot = findViewById(R.id.imageBot);

        //For the all event listeners
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addBotFromForm();
            }
        });

        buttonShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                displayBots();
            }
        });

        buttonBattle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ArrayList<Bot> bots = dbHelper.getAllBots();

                if(bots.size() >= 2)
                {
                    battle(bots.get(0), bots.get(1));
                } else{
                    textOutput.setText("Need 2 Bots for Battle!!!");
                }

            }
        });
    }

    public void clearFields()
    {
        editName.setText("");
        editType.setText("");
        editPower.setText("");
        editHealth.setText("");

    }

    public void addBotFromForm()
    {
        String name = editName.getText().toString().trim();
        String type = editType.getText().toString().trim();
        String powerStr = editPower.getText().toString().trim();
        String healthStr = editHealth.getText().toString().trim();

        if (name.isEmpty() || type.isEmpty() || powerStr.isEmpty() || healthStr.isEmpty()) {
            textOutput.setText("Error: Please fill in all fields!");
            return;
        }

        try {
            int power = Integer.parseInt(powerStr);
            int health = Integer.parseInt(healthStr);

            String safeName = name.replace(" ", "");
            String imageURL = "https://robohash.org/" + safeName + ".png";

            //Use the new constructors
            Bot bot = new Bot(name, type, power, health, imageURL);
            dbHelper.addBot(bot);

            textOutput.setText("Bot added!\n\nAvatar URL:\n" + imageURL);

            new ImageLoader(imageBot).execute(imageURL);

            //Maybe clear fields???
            clearFields();
        } catch (NumberFormatException e) {
            textOutput.setText("Error: Power and Health must be valid numbers!");
        }
    }

    public void displayBots()
    {
        ArrayList<Bot> bots = dbHelper.getAllBots();
        StringBuilder builder = new StringBuilder();

        for(Bot bot : bots)
        {
            builder.append(bot.getName())
                    .append(" | ")
                    .append(bot.getType())
                    .append(" | Power: ")
                    .append(bot.getPower())
                    .append(" | Health: ")
                    .append(bot.getHealth())
                    .append(" | Wins: ")
                    .append(bot.getWins())
                    .append("W - ")
                    .append(bot.getLosses())
                    .append("L")
                    .append("\nAvatar: ")
                    .append(bot.getImageUrl())
                    .append("\n\n");
        }

        textOutput.setText(builder.toString());
    }

    public void battle(Bot bot1, Bot bot2)
    {
        StringBuilder result = new StringBuilder();
        result.append("BATTLE: ").append(bot1.getName()).append(" vs ").append(bot2.getName()).append("\n");

        if (bot1.getPower() > bot2.getPower())
        {
            bot1.setWins(bot1.getWins() + 1);
            bot2.setLosses(bot2.getLosses() + 1);
            result.append("WINNER: ").append(bot1.getName()).append("!");
        } else if (bot2.getPower() > bot1.getPower()) {
            bot2.setWins(bot2.getWins() + 1);
            bot1.setLosses(bot1.getLosses() + 1);
            result.append("WINNER: ").append(bot2.getName()).append("!");
        } else {
            result.append("DRAW! Both bots are equally matched.");
        }

        dbHelper.updateBattleRecord(bot1);
        dbHelper.updateBattleRecord(bot2);

        textOutput.setText(result.toString());
    }
}