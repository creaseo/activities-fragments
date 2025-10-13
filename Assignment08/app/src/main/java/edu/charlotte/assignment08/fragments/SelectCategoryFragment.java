package edu.charlotte.assignment08.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import edu.charlotte.assignment08.R;
import edu.charlotte.assignment08.databinding.FragmentSelectCategoryBinding;
import edu.charlotte.assignment08.databinding.FragmentTaskDetailsBinding;
import edu.charlotte.assignment08.databinding.SelectionListItemBinding;
import edu.charlotte.assignment08.models.Data;

public class SelectCategoryFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    public SelectCategoryFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    FragmentSelectCategoryBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSelectCategoryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        String[] cats = Data.categories;

        RecyclerView recyclerView = binding.recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        CategoryRecyclerViewAdapter adapter = new CategoryRecyclerViewAdapter(cats);
        recyclerView.setAdapter(adapter);


        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancelCategory();
            }
        });
    }
    class CategoryRecyclerViewAdapter extends RecyclerView.Adapter<CategoryRecyclerViewAdapter.CategoryViewHolder> {
        String[] categories;
        SelectionListItemBinding binding;
        public CategoryRecyclerViewAdapter(String[] cats) {
            this.categories = cats;
        }

        @NonNull
        @Override
        public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            binding = SelectionListItemBinding.inflate(getLayoutInflater(), parent, false);
            return new CategoryViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
            holder.mBinding.textView.setText(categories[position]);
        }

        @Override
        public int getItemCount() {
            return categories.length;
        }

        class CategoryViewHolder extends RecyclerView.ViewHolder {
            SelectionListItemBinding mBinding;
            public CategoryViewHolder(@NonNull SelectionListItemBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.submitCategory(mBinding.textView.getText().toString());
                    }
                });
            }
        }
    }

    CategoryListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (CategoryListener) context;
    }

    public interface CategoryListener {
        void cancelCategory();
        void submitCategory(String cat);
    }
}