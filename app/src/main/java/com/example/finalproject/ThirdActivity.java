// I took this code from out "Favortite Places" project.
// I replaced all of the former names, nicknames and drawables with those I found on the internet for my playlists
// I also replaces all URL with those that coincided with my vison for the app.
// at the bottom of the page there is an intent that allows a user to go to the previous page back to the 2nd playlist
package com.example.finalproject;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThirdActivity extends AppCompatActivity {
    ListView list;
    String[] name={"100 Best Albums: Apple Music","Spotify: Most Streamed All Time","Rolling Stone: Best 500 Albums All Time",
            "Billboard's Top 100 Rap Albums", "Top 40 Pop Albums all time", "Illustrate Magazine's Top R&B albums All Time!", "U Discover's Greatest Rock Albums Ever"};
    String[] nickname={"100 Best According To Apple!","Spotify's Most Streamed Artist All Time.",
            "Rolling Stone Top 500!", "Billboard's Top 100 Rap Albums!", "Top 40's Greatest Pop Albums!", "Best R&B Albums. Ever.", "U Discover: Greatest Of All Time: Rock Edition"};
    Integer[] imageid={R.drawable.apple_100_best, R.drawable.spotify,
            R.drawable.rolling_stone, R.drawable.billboard_logo, R.drawable.top40weekly,
            R.drawable.illustrate_magazine_logo, R.drawable.udiscover_music_placer_image};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.third_activity);
        FourthActivity ken = new FourthActivity(this, name,nickname,imageid);
        list=findViewById(R.id.list);
        list.setEmptyView(findViewById(R.id.empty));
        list.setAdapter(ken);
        list.setOnItemClickListener(new ClickEvent());
    }

    public class ClickEvent implements AdapterView.OnItemClickListener{

        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id)
        {
            switch (position)
            {
                case 0: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://100best.music.apple.com/us"));
                    startActivity(i);
                    break;
                }

                case 1: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://newsroom.spotify.com/2026-04-23/spotify-20-most-streamed-music-podcasts-audiobooks/"));
                    startActivity(i);
                    break;
                }

                case 2: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.rollingstone.com/music/music-lists/best-albums-of-all-time-1062063/"));
                    startActivity(i);
                    break;
                }

                case 3: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.billboard.com/lists/best-rap-albums-all-time/"));
                    startActivity(i);
                    break;
                }

                case 4: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://top40weekly.com/best-pop-albums-ever/"));
                    startActivity(i);
                    break;
                }

                case 5: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://illustratemagazine.com/the-best-rb-albums-of-all-time-a-definitive-ranking/"));
                    startActivity(i);
                    break;
                }

                case 6: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.udiscovermusic.com/stories/the-greatest-rock-albums/"));
                    startActivity(i);
                    break;
                }

            }

        }
    }

    public void BackToPlaylist(View v)
    {
        Intent intent2=new Intent(ThirdActivity.this, SecondActivity2.class);
        startActivity(intent2);

    }
}