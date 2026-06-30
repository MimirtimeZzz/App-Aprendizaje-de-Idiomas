package com.example.linguapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Adapter de ejemplo para el RecyclerView de tarjetas de memoria.
 * Trabaja completamente en memoria (sin conexión a base de datos).
 */
public class FlashcardAdapter extends RecyclerView.Adapter<FlashcardAdapter.FlashcardViewHolder> {

    private final List<Flashcard> flashcardList;

    public FlashcardAdapter(List<Flashcard> flashcardList) {
        this.flashcardList = flashcardList;
    }

    @NonNull
    @Override
    public FlashcardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_flashcard, parent, false);
        return new FlashcardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FlashcardViewHolder holder, int position) {
        Flashcard card = flashcardList.get(position);

        holder.tvWord.setText(card.getWord());
        holder.tvTranslation.setText(card.getTranslation());
        holder.tvCategory.setText(card.getCategory());

        switch (card.getDifficulty()) {
            case Flashcard.DIFFICULTY_MEDIUM:
                holder.tvDifficulty.setText("Medio");
                holder.tvDifficulty.setBackgroundResource(R.drawable.bg_badge_medium);
                break;
            case Flashcard.DIFFICULTY_HARD:
                holder.tvDifficulty.setText("Difícil");
                holder.tvDifficulty.setBackgroundResource(R.drawable.bg_badge_hard);
                break;
            default:
                holder.tvDifficulty.setText("Fácil");
                holder.tvDifficulty.setBackgroundResource(R.drawable.bg_badge_easy);
                break;
        }

        // Tarjeta interactiva: al tocarla se muestra/oculta la traducción (sin BD, solo UI)
        holder.tvTranslation.setVisibility(View.GONE);
        holder.tvHint.setVisibility(View.VISIBLE);

        holder.cardRoot.setOnClickListener(v -> {
            boolean isShown = holder.tvTranslation.getVisibility() == View.VISIBLE;
            holder.tvTranslation.setVisibility(isShown ? View.GONE : View.VISIBLE);
            holder.tvHint.setVisibility(isShown ? View.VISIBLE : View.GONE);
        });
    }

    @Override
    public int getItemCount() {
        return flashcardList.size();
    }

    static class FlashcardViewHolder extends RecyclerView.ViewHolder {
        View cardRoot;
        TextView tvWord, tvTranslation, tvCategory, tvDifficulty, tvHint;

        FlashcardViewHolder(@NonNull View itemView) {
            super(itemView);
            cardRoot = itemView.findViewById(R.id.cardRoot);
            tvWord = itemView.findViewById(R.id.tvWord);
            tvTranslation = itemView.findViewById(R.id.tvTranslation);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDifficulty = itemView.findViewById(R.id.tvDifficulty);
            tvHint = itemView.findViewById(R.id.tvHint);
        }
    }
}
