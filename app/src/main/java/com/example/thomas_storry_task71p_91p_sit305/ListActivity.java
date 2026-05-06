package com.example.thomas_storry_task71p_91p_sit305;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class ListActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private List<LostFoundItem> itemList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        dbHelper = new DatabaseHelper(this);
        listView = findViewById(R.id.listView);
        Spinner filterSpinner = findViewById(R.id.filterSpinner);
        EditText etSearch = findViewById(R.id.etSearch);

        loadAllItems();

        // This is the Category filter
        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(this, R.array.categories_filter, android.R.layout.simple_spinner_item);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        filterSpinner.setAdapter(spinnerAdapter);

        filterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                if (selected.equals("All")) {
                    loadAllItems();
                } else {
                    loadItemsByCategory(selected);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (adapter != null) adapter.getFilter().filter(s);
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            if (position < itemList.size()) {
                LostFoundItem selectedItem = itemList.get(position);
                Intent intent = new Intent(ListActivity.this, ItemDetailActivity.class);
                intent.putExtra("item", selectedItem);
                startActivity(intent);
            }
        });
    }

    private void loadAllItems() {
        itemList = dbHelper.getAllItems();
        displayItems();
    }

    private void loadItemsByCategory(String category) {
        itemList = dbHelper.getItemsByCategory(category);
        displayItems();
    }

    private void displayItems() {
        String[] displayList = new String[itemList.size()];
        for (int i = 0; i < itemList.size(); i++) {
            LostFoundItem item = itemList.get(i);
            displayList[i] = item.getPostType() + ": " + item.getDescription() + "\n" + item.getDate() + " • " + item.getLocation();
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAllItems();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}