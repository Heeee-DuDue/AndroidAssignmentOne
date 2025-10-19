package com.example.campuslife;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String EXTRA_TOPIC_INDEX = "topic_index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // the same form way
    public void onTopicButtonClick(View view) {
        int topicIndex = 0;
        String topicName = "";
        int viewId = view.getId();

        // use if-else
        if (viewId == R.id.btn_facilities) {
            topicIndex = 0;
            topicName = "Facilities";
        } else if (viewId == R.id.btn_events) {
            topicIndex = 1;
            topicName = "Events";
        } else if (viewId == R.id.btn_clubs) {
            topicIndex = 2;
            topicName = "Clubs";
        } else if (viewId == R.id.btn_support) {
            topicIndex = 3;
            topicName = "Support";
        }

        // display Toast（Part E）
        Toast.makeText(this, topicName + " clicked", Toast.LENGTH_SHORT).show();

        // create Intent and then boot DetailActivity（Part G）
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(EXTRA_TOPIC_INDEX, topicIndex);
        startActivity(intent);
    }
}