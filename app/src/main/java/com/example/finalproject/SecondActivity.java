package com.example.finalproject;

import android.content.Intent;
import android.os.Bundle;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    // The image button variables below are used for the play/pause buttons on my second page
    ImageButton play;
    ImageButton playb;
    ImageButton playc;

    ImageButton playd;


    // Media player variables below will allow the
// mp3 files in the app to be run.
    MediaPlayer mj;

    MediaPlayer lhill;

    MediaPlayer marvin;

    MediaPlayer kanye;


    ImageButton currentButton;
    MediaPlayer currentPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.second_activity);

        // all play/pause buttons are attached to the
        // above variables by their id's in the xml file
        play=findViewById(R.id.play1);
        playb=findViewById(R.id.play2);
        playc=findViewById(R.id.play3);
        playd=findViewById(R.id.play4);

        // all mp3 files are attached to their raw file locations below
        mj=MediaPlayer.create(this, R.raw.human_nature);
        lhill=MediaPlayer.create(this, R.raw.ex_factor);
        marvin=MediaPlayer.create(this, R.raw.whats_going_on);
        kanye=MediaPlayer.create(this,R.raw.heard_em_say);

    }
    // The "Play" methods below will  allow media to play when their image button is pressed.
    // The methods will also check to see if any other media is playing.
    // If there is media playing, whichever image button that was pressed to play it, will
    // change from the play button, to the pause button until the button is pressed again, pausing the
    // song and reverting the pause button image back to play.


    public void Play(View v)
    {
        if (mj.isPlaying())
        {
            mj.pause();
            // I was able to create play and pause button with clip art that androis stuido contains
            // I was also able to color the buttons to align with the colors in the rest of the app
            play.setImageResource(R.drawable.play_button);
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

            mj.start();
            play.setImageResource(R.drawable.pause_button);

            currentPlayer = mj;
            currentButton = play;
        }
    }



    public void Play2(View v)
    {
        if (marvin.isPlaying())
        {
            marvin.pause();
            playb.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
            stopCurrentSong();

            marvin.start();
            playb.setImageResource(R.drawable.pause_button);

            currentPlayer = marvin;
            currentButton = playb;
        }
    }


    public void Play3(View v)
    {
        if (lhill.isPlaying())
        {
            lhill.pause();
            playc.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
            stopCurrentSong();

            lhill.start();
            playc.setImageResource(R.drawable.pause_button);

            currentPlayer = lhill;
            currentButton = playc;
        }
    }

    public void Play4(View v)
    {
        if (kanye.isPlaying())
        {
            kanye.pause();
            playd.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
            stopCurrentSong();

            kanye.start();
            playd.setImageResource(R.drawable.pause_button);

            currentPlayer = kanye;
            currentButton = playd;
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

    public void NextPage(View v)
    {
        Intent intent2=new Intent(SecondActivity.this, SecondActivity2.class);
        startActivity(intent2);

    }



}

