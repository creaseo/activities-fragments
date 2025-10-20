package edu.charlotte.assignment10.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

import edu.charlotte.assignment10.R;
import edu.charlotte.assignment10.databinding.FragmentFilterBinding;
import edu.charlotte.assignment10.databinding.ListItemImageFilterBinding;
import edu.charlotte.assignment10.databinding.ListItemTextFilterBinding;
import edu.charlotte.assignment10.models.Mood;
import edu.charlotte.assignment10.models.User;

public class FilterFragment extends Fragment {
    public FilterFragment() {
        // Required empty public constructor
    }

    FragmentFilterBinding binding;
    ArrayList<User> users;
    ArrayList<Character> firstLetters = new ArrayList<>();
    ArrayList<String> mAges = new ArrayList<>();
    ArrayList<Mood> moods = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFilterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        users = mListener.getAllUsers();
        for (User user : users) {
            Character letter = user.getName().charAt(0);
            if (!firstLetters.contains(letter)) {
                firstLetters.add(letter);
            }
            String age = user.getAgeGroup().substring(0,5);
            if (!mAges.contains(age)) {
                mAges.add(age);
                Log.d("demo", "age: " + age);
            }
            Mood mood = user.getMood();
            if (!moods.contains(mood)) {
                moods.add(mood);
            }
        }
        binding.buttonClearFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancelFilter();
            }
        });

        RecyclerView recyclerViewName = binding.recyclerViewName;
        recyclerViewName.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        NameRecyclerViewAdapter adapter = new NameRecyclerViewAdapter(firstLetters);
        recyclerViewName.setAdapter(adapter);

        RecyclerView recyclerViewAge = binding.recyclerViewAge;
        recyclerViewAge.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        AgeRecyclerViewAdapter adapterAge = new AgeRecyclerViewAdapter(mAges);
        recyclerViewAge.setAdapter(adapterAge);

        RecyclerView recyclerViewMood = binding.recyclerViewFeeling;
        recyclerViewMood.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        MoodRecyclerViewAdapter adapterMood = new MoodRecyclerViewAdapter(moods);
        recyclerViewMood.setAdapter(adapterMood);
    }
    class NameRecyclerViewAdapter extends RecyclerView.Adapter<NameRecyclerViewAdapter.NameViewHolder> {

        ListItemTextFilterBinding binding;
        ArrayList<Character> letters;
        public NameRecyclerViewAdapter(ArrayList<Character> letters) {
            this.letters = letters;
        }

        @NonNull
        @Override
        public NameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            binding = ListItemTextFilterBinding.inflate(getLayoutInflater(), parent, false);
            return new NameViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull NameViewHolder holder, int position) {
            holder.letter = letters.get(position);
            holder.setName();
        }

        @Override
        public int getItemCount() {
            return letters.size();
        }

        class NameViewHolder extends RecyclerView.ViewHolder {
            ListItemTextFilterBinding mBinding;
            Character letter;
            public NameViewHolder(@NonNull ListItemTextFilterBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.filterByName(String.valueOf(letter));
                    }
                });
            }
            public void setName() {
                mBinding.textView.setText(String.valueOf(letter));
            }
        }
    }
    class AgeRecyclerViewAdapter extends RecyclerView.Adapter<AgeRecyclerViewAdapter.AgeViewHolder> {

        ListItemTextFilterBinding binding;
        ArrayList<String> ages;
        public AgeRecyclerViewAdapter(ArrayList<String> ages1) {
            this.ages = ages1;
        }

        @NonNull
        @Override
        public AgeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            binding = ListItemTextFilterBinding.inflate(getLayoutInflater(), parent, false);
            return new AgeViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull AgeViewHolder holder, int position) {
            holder.mBinding.textView.setText(ages.get(position));
        }

        @Override
        public int getItemCount() {
            return ages.size();
        }

        class AgeViewHolder extends RecyclerView.ViewHolder {

            ListItemTextFilterBinding mBinding;
            public AgeViewHolder(@NonNull ListItemTextFilterBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.filterByAge(mBinding.textView.getText().toString());
                    }
                });
            }
        }
    }
    class MoodRecyclerViewAdapter extends RecyclerView.Adapter<MoodRecyclerViewAdapter.MoodViewHolder> {
        ListItemImageFilterBinding binding;
        ArrayList<Mood> moods;

        public MoodRecyclerViewAdapter(ArrayList<Mood> moods) {
            this.moods = moods;
        }

        @NonNull
        @Override
        public MoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            binding = ListItemImageFilterBinding.inflate(getLayoutInflater(), parent, false);
            return new MoodViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull MoodViewHolder holder, int position) {
            holder.mood = moods.get(position);
            holder.mBinding.imageView.setImageResource(moods.get(position).getImageResourceId());
        }

        @Override
        public int getItemCount() {
            return moods.size();
        }

        class MoodViewHolder extends RecyclerView.ViewHolder {

            ListItemImageFilterBinding mBinding;
            Mood mood;
            public MoodViewHolder(@NonNull ListItemImageFilterBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.filterByMood(mood);
                    }
                });
            }
        }
    }

    FilterListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (FilterListener) context;
    }

    public interface FilterListener {
        ArrayList<User> getAllUsers();
        void cancelFilter();
        void filterByName(String letter);
        void filterByAge(String age);
        void filterByMood(Mood mood);
    }
}