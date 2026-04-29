package com.example.recycleviewprojects2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.LinkedList;

/**
 * WordListAdapter menghubungkan data (LinkedList) ke RecyclerView.
 * Class ini bertanggung jawab untuk membuat ViewHolder dan mengikat data ke view.
 */
public class WordListAdapter extends RecyclerView.Adapter<WordListAdapter.WordViewHolder> {

    private final LinkedList<String> mWordList;
    private final LayoutInflater mInflater;

    public WordListAdapter(Context context, LinkedList<String> wordList) {
        mInflater = LayoutInflater.from(context);
        this.mWordList = wordList;
    }

    /**
     * Dipanggil saat RecyclerView membutuhkan ViewHolder baru.
     */
    @NonNull
    @Override
    public WordListAdapter.WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View mItemView = mInflater.inflate(R.layout.wordlist_item, parent, false);
        return new WordViewHolder(mItemView, this);
    }

    /**
     * Dipanggil untuk menghubungkan data dengan ViewHolder pada posisi tertentu.
     */
    @Override
    public void onBindViewHolder(@NonNull WordListAdapter.WordViewHolder holder, int position) {
        String mCurrent = mWordList.get(position);
        holder.wordItemView.setText(mCurrent);
    }

    /**
     * Mengembalikan jumlah item dalam dataset.
     */
    @Override
    public int getItemCount() {
        return mWordList.size();
    }

    /**
     * ViewHolder class untuk menampung referensi view agar efisien.
     */
    class WordViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        public final TextView wordItemView;
        final WordListAdapter mAdapter;

        public WordViewHolder(View itemView, WordListAdapter adapter) {
            super(itemView);
            wordItemView = itemView.findViewById(R.id.word);
            this.mAdapter = adapter;
            // Menambahkan listener klik pada item view
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            // Mendapatkan posisi item yang diklik
            int mPosition = getLayoutPosition();
            // Mengambil elemen data berdasarkan posisi
            String element = mWordList.get(mPosition);
            // Memberikan aksi (contoh: Toast)
            Toast.makeText(v.getContext(), "Clicked " + element, Toast.LENGTH_SHORT).show();
            
            // Contoh modifikasi data: ubah teks item yang diklik
            mWordList.set(mPosition, "Clicked! " + element);
            // Memberitahu adapter bahwa data telah berubah agar view diperbarui
            mAdapter.notifyItemChanged(mPosition);
        }
    }
}