// I pretty much replicated the coding from my SecondActivity.java for this file. All methods are the same with the appropriate file names and variables.
package com.example.finalproject;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity2 extends AppCompatActivity {
    ImageButton playe;
    ImageButton playf;
    ImageButton playg;

    MediaPlayer nas;

    MediaPlayer stevie;

    MediaPlayer richard;

    ImageButton currentButton;

    MediaPlayer currentPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.second_activity2);
        playe=findViewById(R.id.play5);
        playf=findViewById(R.id.play6);
        playg=findViewById(R.id.play7);

        // all mp3 files are attached to their raw file locations below
        nas=MediaPlayer.create(this, R.raw.ny_state_of_mind);
        stevie=MediaPlayer.create(this, R.raw.knocks_me_off_my_feet);
        richard=MediaPlayer.create(this, R.raw.tutti_fruti);

    }

    public void Play5(View v)
    {
        if (nas.isPlaying())
        {
            nas.pause();
            playe.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
            // Because of the "stopCurrentSong" method, if one media is playing, and another button is pressed, the current
            // media playing will pause, its button will revert back to the play image
            // Then the song who had its button most recently pressed will play and the
            // play image button for the song will revert to the pause image.
            stopCurrentSong();

            nas.start();
            playe.setImageResource(R.drawable.pause_button);

            currentPlayer = nas;
            currentButton = playe;
        }
    }



    public void Play6(View v)
    {
        if (stevie.isPlaying())
        {
            stevie.pause();
            playf.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
            stopCurrentSong();

            stevie.start();
            playf.setImageResource(R.drawable.pause_button);

            currentPlayer = stevie;
            currentButton = playf;
        }
    }


    public void Play7(View v)
    {
        if (richard.isPlaying())
        {
            richard.pause();
            playg.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
            stopCurrentSong();

            richard.start();
            playg.setImageResource(R.drawable.pause_button);

            currentPlayer = richard;
            currentButton = playg;
        }
    }

    // the method below will stop the current playing song
    // if another image button is pressed for a differnt song
    public void stopCurrentSong()
    {
        if (currentPlayer != null)
        {
            currentPlayer.pause();
            currentButton.setImageResource(R.drawable.play_button);
        }
    }


    public void BackTo1st(View v)
    {
        Intent intent2=new Intent(SecondActivity2.this, SecondActivity.class);
        startActivity(intent2);

    }

    public void ChartLists(View v)
    {
        Intent intent2=new Intent(SecondActivity2.this, ThirdActivity.class);
        startActivity(intent2);

    }
}
