package com.example.thomas_storry_task71p_91p_sit305;

import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ItemDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_detail);

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        LostFoundItem item = (LostFoundItem) getIntent().getSerializableExtra("item");

        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvDetails = findViewById(R.id.tvDetails);
        ImageView ivItem = findViewById(R.id.ivItem);
        Button btnRemove = findViewById(R.id.btnRemove);

        if (item != null) {
            tvTitle.setText(item.getPostType() + ": " + item.getDescription());

            tvDetails.setText(
                    "Name: " + item.getName() + "\n" +
                            "Phone: " + item.getPhone() + "\n" +
                            "Date: " + item.getDate() + "\n" +
                            "Location: " + item.getLocation() + "\n" +
                            "Category: " + item.getCategory()
            );

            // for image loading
            if (!item.getImagePath().isEmpty()) {
                try {
                    Uri imageUri = Uri.parse(item.getImagePath());
                    ivItem.setImageURI(imageUri);
                } catch (Exception e) {
                    ivItem.setImageResource(android.R.drawable.ic_menu_gallery);
                    Toast.makeText(this, "Could not load image", Toast.LENGTH_SHORT).show(); //Debug to see if the image does not load when clicking on the advert in the list
                }
            }


            btnRemove.setOnClickListener(v -> {
                DatabaseHelper dbHelper = new DatabaseHelper(this);
                dbHelper.deleteItem(item.getId());
                Toast.makeText(this, "Item Removed Successfully", Toast.LENGTH_SHORT).show();
                finish();
            });
        }
    }
}