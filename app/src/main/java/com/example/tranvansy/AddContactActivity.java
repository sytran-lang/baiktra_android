package com.example.tranvansy;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddContactActivity extends AppCompatActivity {

    EditText etName, etPhone, etEmail;
    Button btnSave;
    ContactRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_contact);


        etName = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        etEmail = findViewById(R.id.et_email);
        btnSave = findViewById(R.id.btn_save);

        repository = new ContactRepository();


        btnSave.setOnClickListener(v -> {
            saveContact();
        });
    }

    private void saveContact() {

        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();


        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Tên và SĐT không được để trống", Toast.LENGTH_SHORT).show();
            return;
        }


        Contact newContact = new Contact(name, phone, email);


        repository.addContact(this, newContact);

        Toast.makeText(this, "Đã lưu liên hệ", Toast.LENGTH_SHORT).show();
        finish();
    }
}