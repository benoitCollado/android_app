package com.example.mycatalogapp.adapters;

import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.mycatalogapp.R;
import com.example.mycatalogapp.models.MediaItem;
import com.example.mycatalogapp.models.ReadBooks;

import java.util.List;
import android.util.Log;

public class MediaAdapter extends RecyclerView.Adapter<MediaAdapter.ViewHolder> {
    public interface OnItemClick {
        void onClick(MediaItem item);
    }

    List<MediaItem> list;
    OnItemClick listener;

    List<ReadBooks> readList;

    public MediaAdapter(List<MediaItem> list, List<ReadBooks> readList, OnItemClick listener) {
        this.list = list;
        this.listener = listener;
        this.readList = readList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_media, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MediaItem item = list.get(position);
        holder.title.setText(item.getTitle());
        holder.author.setText(item.getAuthor());
        Log.d("recyclerview :", "author de l'item :" + item.getAuthor());
        Glide.with(holder.itemView.getContext()).load(item.getImageUrl()).into(holder.image);


        int color = 0xFFFFCDD2;

        for(ReadBooks readBook : readList) {
            if(readBook.getBookId() != null && readBook != null){
                if(readBook.getBookId().equals(item.getId()) && readBook.getRead()){
                    color = 0xFFA5D6A7;
                }
             }
        }
        holder.itemView.setBackgroundColor(color);
        holder.itemView.setOnClickListener(v -> listener.onClick(item));
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        ImageView image;
        TextView author;
        ViewHolder(View v) {
            super(v);
            title = v.findViewById(R.id.mediaTitle);
            author = v.findViewById(R.id.mediaAuthor);
            image = v.findViewById(R.id.mediaImage);
        }
    }
}
