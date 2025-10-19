package com.example.campuslife;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    
    private static final String EXTRA_TOPIC_INDEX = "topic_index";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        
        //get index
        int topicIndex = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, 0);
        
        // initialize view
        TextView tvTitle = findViewById(R.id.tv_title);
        ImageView ivImage = findViewById(R.id.iv_image);
        TextView tvContent = findViewById(R.id.tv_content);
        
        // get data from arrays.xml（Part H)
        String[] topics = getResources().getStringArray(R.array.string_array_titles);
        String[] details = getResources().getStringArray(R.array.string_array_content);
        String[] images = getResources().getStringArray(R.array.string_array_images);
        // set content（no if/switch）
        tvTitle.setText(topics[topicIndex]);
        tvContent.setText(details[topicIndex]);
        
        // set image（get ID）
        String imageName = images[topicIndex];
        int imageResourceId = getResources().getIdentifier(
            imageName, "drawable", getPackageName());
        ivImage.setImageResource(imageResourceId);
    }
}