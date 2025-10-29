package com.example.tranvansy;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ContactRepository {
    private static final String PREFS_NAME = "ContactPrefs";
    private static final String CONTACTS_KEY = "Contacts";
    private Gson gson = new Gson();


    private SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }


    public void saveContacts(Context context, List<Contact> contacts) {
        SharedPreferences.Editor editor = getPrefs(context).edit();

        String jsonContacts = gson.toJson(contacts);
        editor.putString(CONTACTS_KEY, jsonContacts);
        editor.apply();
    }


    public List<Contact> loadContacts(Context context) {
        String jsonContacts = getPrefs(context).getString(CONTACTS_KEY, null);

        if (jsonContacts == null) {
            return new ArrayList<>();
        }


        Type type = new TypeToken<ArrayList<Contact>>() {}.getType();
        return gson.fromJson(jsonContacts, type);
    }


    public void addContact(Context context, Contact contact) {
        List<Contact> contacts = loadContacts(context);
        contacts.add(contact);
        saveContacts(context, contacts);
    }
}