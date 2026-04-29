package com.example.recycleviewprojects2;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.LinkedList;

import android.widget.Button;

import java.util.LinkedList;

public class MainActivity extends AppCompatActivity {

    // Sumber data sederhana berupa LinkedList
    private final LinkedList<String> mWordList = new LinkedList<>();
    private RecyclerView mRecyclerView;
    private WordListAdapter mAdapter;
    private Button mResetButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Menyiapkan data awal
        initializeData();

        // 2. Mendapatkan referensi view
        mRecyclerView = findViewById(R.id.recyclerview);
        mResetButton = findViewById(R.id.button_reset);

        // 3. Setup Adapter & LayoutManager
        mAdapter = new WordListAdapter(this, mWordList);
        mRecyclerView.setAdapter(mAdapter);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 4. Logika tombol reset
        mResetButton.setOnClickListener(v -> {
            resetListData();
        });
    }

    /**
     * Mengisi data ke dalam LinkedList dengan kata-kata spesifik
     */
    private void initializeData() {
        mWordList.addLast("1 sate");
        mWordList.addLast("2 mangga");
        mWordList.addLast("3 bakso tanpa tepung");
        mWordList.addLast("4 kota ini");
        mWordList.addLast("5 tak sama");
        mWordList.addLast("6 lantas");
        mWordList.addLast("7 wak tempe");
        mWordList.addLast("8 nasi dua batu");
        mWordList.addLast("9 someone");
        mWordList.addLast("10 serah");
    }

    /**
     * Mengembalikan data ke kondisi semula dan memberitahu adapter
     */
    private void resetListData() {
        // Kosongkan list
        mWordList.clear();
        // Isi ulang dengan data original
        initializeData();
        // Beritahu adapter bahwa seluruh dataset berubah
        mAdapter.notifyDataSetChanged();
    }
}