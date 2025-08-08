package com.aligur.taboogame;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CardLoader {

    public static List<Card> loadCards(Context context, String category) {
        List<Card> cardList = new ArrayList<>();

        try {
            InputStream is = context.getAssets().open("card_data.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String jsonStr = new String(buffer, StandardCharsets.UTF_8);

            JSONObject root = new JSONObject(jsonStr);
            JSONArray cardsArray = root.getJSONArray(category);

            for (int i = 0; i < cardsArray.length(); i++) {
                JSONObject obj = cardsArray.getJSONObject(i);
                String word = obj.getString("word");

                JSONArray tabooArr = obj.getJSONArray("tabooWords");
                List<String> tabooWords = new ArrayList<>();
                for (int j = 0; j < tabooArr.length(); j++) {
                    tabooWords.add(tabooArr.getString(j));
                }

                cardList.add(new Card(word, tabooWords));
            }

        } catch (Exception e) {
            Log.e("CardLoader", "Error loading cards: " + e.getMessage());
        }

        return cardList;
    }
}
