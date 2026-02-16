package com.example.mytpnews.adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.mytpnews.DetailsActivity;
import com.example.mytpnews.R;
import com.example.mytpnews.models.Article;

import java.util.List;

// ArticleAdapter is a bridge between the data (List<Article>)
// and the RecyclerView (UI list)
public class ArticleAdapter extends RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder> {

    // This list holds all the articles that will be displayed
    private List<Article> articles;

    // Constructor: when we create the adapter,
    // we pass the list of articles from the Activity
    public ArticleAdapter(List<Article> articles) {
        this.articles = articles; // store the list inside the adapter
    }

    // This method is called when RecyclerView needs to create
    // a new row (a new item view)
    @Override
    public ArticleViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        // LayoutInflater converts XML layout (item_article.xml)
        // into a real View object
        View view = LayoutInflater
                .from(parent.getContext()) // get context from parent
                .inflate(R.layout.item_article, parent, false);

        // Create a new ViewHolder and give it the inflated view
        return new ArticleViewHolder(view);
    }

    // This method is called to fill each row with data
    // position = index of item in the list
    @Override
    public void onBindViewHolder(ArticleViewHolder holder, int position) {

        // Get the current article based on position
        Article current = articles.get(position);

        // Set the article title into TextView
        holder.title.setText(current.getTitle());

        // Set the article body into TextView
        holder.body.setText(current.getBody());

        // Load image using Glide library
        // Glide downloads image in background (no freeze)
        Glide.with(holder.itemView.getContext())
                .load(current.getImageUrl()) // URL of image
                .into(holder.image); // put image inside ImageView

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(v.getContext(), DetailsActivity.class);

            intent.putExtra("title", current.getTitle());
            intent.putExtra("body", current.getBody());
            intent.putExtra("image", current.getImageUrl());

            v.getContext().startActivity(intent);
        });

    }

    // This tells RecyclerView how many items we have
    @Override
    public int getItemCount() {

        // Return total number of articles
        return articles.size();
    }

    // ViewHolder class holds references to views
    // This improves performance (avoids repeated findViewById)
    public static class ArticleViewHolder
            extends RecyclerView.ViewHolder {

        // These represent the views inside item_article.xml
        TextView title, body;
        ImageView image;

        // Constructor receives the row view
        public ArticleViewHolder(View itemView) {
            super(itemView);

            // Connect Java variables with XML views
            title = itemView.findViewById(R.id.txtTitle);
            body = itemView.findViewById(R.id.txtBody);
            image = itemView.findViewById(R.id.imgArticle);
        }
    }
}
