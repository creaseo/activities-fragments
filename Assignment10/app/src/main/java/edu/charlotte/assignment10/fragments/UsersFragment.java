package edu.charlotte.assignment10.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.MenuView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.Comparator;

import edu.charlotte.assignment10.databinding.FragmentUsersBinding;
import edu.charlotte.assignment10.databinding.ListItemUserBinding;
import edu.charlotte.assignment10.models.Data;
import edu.charlotte.assignment10.models.Mood;
import edu.charlotte.assignment10.models.User;

public class UsersFragment extends Fragment {
    public UsersFragment() {
        // Required empty public constructor
    }

    FragmentUsersBinding binding;
    ArrayList<User> mUsers = new ArrayList<>();
    ArrayList<User> displayUsers = new ArrayList<>();
    UsersRecyclerViewAdapter adapter;

    String sortCategory;
    public void setSortCategory(String cat) {
        this.sortCategory = cat;
    }
    int sortDirection;
    public void setSortDirection(int dir) {
        this.sortDirection = dir;
    }
    String filterName;
    public void setFilterName(String letter) {
        this.filterName = letter;
    }
    private ArrayList<User> filterByName(String letter) {
        ArrayList<User> filtered = new ArrayList<>();
        for (User user : mUsers) {
            if (user.getName().startsWith(letter)) {
                filtered.add(user);
            }
        }
        return filtered;
    }

    String filterAge;
    public void setFilterAge(String age) {
        this.filterAge = age;
    }
    private ArrayList<User> filterByAge(String age) {
        ArrayList<User> filtered = new ArrayList<>();
        for (User user : mUsers) {
            if (user.getAgeGroup().startsWith(age)) {
                filtered.add(user);
            }
        }
        return filtered;
    }

    Mood filterMood;
    public void setFilterMood(Mood mood) {
        this.filterMood = mood;
    }
    private ArrayList<User> filterByMood(Mood mood) {
        ArrayList<User> filtered = new ArrayList<>();
        for (User user : mUsers) {
            if (user.getMood().equals(mood)) {
                filtered.add(user);
            }
        }
        return filtered;
    }

    String[] ageGroups = Data.getAgeGroups();
    Mood[] moods = Data.getMoods();
    public int getAgeIndex(String age) {
        for (int i = 0; i < ageGroups.length; i++) {
            if (ageGroups[i].equals(age)) {
                return i;
            }
        }
        return -1;
    }
    public int getMoodIndex(Mood mood) {
        for (int i = 0; i < moods.length; i++) {
            if (mood.equals(moods[i])) {
                return i;
            }
        }
        return -1;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentUsersBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Users");
        mUsers = mListener.getAllUsers();
        displayUsers = new ArrayList<>(mUsers);

        RecyclerView recyclerView = binding.recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new UsersRecyclerViewAdapter(displayUsers);
        recyclerView.setAdapter(adapter);

        binding.buttonClearAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.clearAll();
                mUsers = mListener.getAllUsers();
                displayUsers = new ArrayList<>(mUsers);
                adapter.users = displayUsers;
                adapter.notifyDataSetChanged();
            }
        });
        binding.buttonAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoAddNew();
            }
        });
        binding.imageViewSort.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoSortSelection();
            }
        });
        binding.imageViewFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoFilterSelection();
            }
        });

        if (filterName != null) {
            binding.textViewFilter.setText(filterName);
            displayUsers = filterByName(filterName);
            adapter.users = displayUsers;
            adapter.notifyDataSetChanged();
        } else if (filterAge != null) {
            binding.textViewFilter.setText(filterAge);
            displayUsers = filterByAge(filterAge);
            adapter.users = displayUsers;
            adapter.notifyDataSetChanged();
        } else if (filterMood != null) {
            binding.textViewFilter.setText(filterMood.getName());
            displayUsers = filterByMood(filterMood);
            adapter.users = displayUsers;
            adapter.notifyDataSetChanged();
        } else {
            binding.textViewFilter.setText("None");
        }

        if (sortCategory != null) {
            if (sortCategory.equals("name")) {
                if (sortDirection == 1) {
                    binding.textViewSort.setText("Name (ASC)");
                    displayUsers.sort(Comparator.comparing(User::getName));
                } else {
                    binding.textViewSort.setText("Name (DESC)");
                    displayUsers.sort(Comparator.comparing(User::getName).reversed());
                }
            } else if (sortCategory.equals("age")) {
                Comparator<User> ageComp = Comparator.comparingInt(user -> getAgeIndex(user.getAgeGroup()));
                if (sortDirection == 1) {
                    binding.textViewSort.setText("Age (ASC)");
                    displayUsers.sort(ageComp);
                } else {
                    binding.textViewSort.setText("Age (DESC)");
                    displayUsers.sort(ageComp.reversed());
                }
            } else if (sortCategory.equals("mood")) {
                Comparator<User> moodComp = Comparator.comparingInt(user -> getMoodIndex(user.getMood()));
                if (sortDirection == 1) {
                    binding.textViewSort.setText("Mood (ASC)");
                    displayUsers.sort(moodComp);
                } else {
                    binding.textViewSort.setText("Mood (DESC)");
                    displayUsers.sort(moodComp.reversed());
                }
            }
            adapter.notifyDataSetChanged();
        } else {
            binding.textViewSort.setText("None");
            displayUsers = new ArrayList<>(mUsers);
            adapter.notifyDataSetChanged();
        }
    }

    class UsersRecyclerViewAdapter extends RecyclerView.Adapter<UsersRecyclerViewAdapter.UsersViewHolder> {

        ListItemUserBinding binding;
        ArrayList<User> users;

        public UsersRecyclerViewAdapter(ArrayList<User> users) {
            this.users = users;
        }

        @NonNull
        @Override
        public UsersViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            binding = ListItemUserBinding.inflate(getLayoutInflater(), parent, false);
            return new UsersViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull UsersViewHolder holder, int position) {
            holder.mUser = users.get(position);
            holder.mBinding.imageViewDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    User user = mUsers.get(position);
                    mUsers.remove(user);
                    displayUsers = new ArrayList<>(mUsers);
                    adapter.users = displayUsers;
                    adapter.notifyDataSetChanged();
                }
            });
            holder.setupUI();
        }

        @Override
        public int getItemCount() {
            return users.size();
        }

        class UsersViewHolder extends RecyclerView.ViewHolder {

            ListItemUserBinding mBinding;
            User mUser;
            public UsersViewHolder(@NonNull ListItemUserBinding binding) {
                super(binding.getRoot());
                mBinding = binding;

                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.gotoUserProfile(mUser);
                    }
                });
            }
            public void setupUI() {
                mBinding.textViewUserName.setText(mUser.getName());
                mBinding.textViewUserAgeGroup.setText(mUser.getAgeGroup());
                mBinding.imageViewUserMood.setImageResource(mUser.getMood().getImageResourceId());
            }
        }
    }

    UsersListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            mListener = (UsersListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement UsersListener");
        }
    }

    public interface UsersListener{
        void clearAll();
        void gotoAddNew();
        ArrayList<User> getAllUsers();
        void gotoUserProfile(User user);
        void gotoSortSelection();
        void gotoFilterSelection();
    }

}