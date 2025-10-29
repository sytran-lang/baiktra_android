package com.example.tranvansy;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ContactAdapter contactAdapter;
    List<Contact> allContactsList;
    ContactRepository repository;
    EditText etSearch;
    FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);


        recyclerView = findViewById(R.id.recycler_view_contacts);
        etSearch = findViewById(R.id.et_search);
        fabAdd = findViewById(R.id.fab_add_contact);

        repository = new ContactRepository();
        allContactsList = new ArrayList<>();


        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        contactAdapter = new ContactAdapter(this, new ArrayList<>());
        recyclerView.setAdapter(contactAdapter);


        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddContactActivity.class);
            startActivity(intent);
        });


        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                filterContacts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();


        loadContactsAndRefreshList();
    }


    private void loadContactsAndRefreshList() {

        allContactsList = repository.loadContacts(this);

        filterContacts(etSearch.getText().toString());
    }


    private void filterContacts(String query) {
        List<Contact> filteredList = new ArrayList<>();
        String lowerCaseQuery = query.toLowerCase();


        for (Contact contact : allContactsList) {

            if (contact.getName().toLowerCase().contains(lowerCaseQuery)) {
                filteredList.add(contact);
            }
        }


        contactAdapter.updateData(filteredList);
    }
}