package edu.charlotte.assignment10.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.sql.Array;
import java.util.Arrays;
import java.util.List;

import edu.charlotte.assignment10.R;
import edu.charlotte.assignment10.databinding.FragmentSelectMoodBinding;
import edu.charlotte.assignment10.databinding.ListItemMoodBinding;
import edu.charlotte.assignment10.models.Data;
import edu.charlotte.assignment10.models.Mood;

public class SelectMoodFragment extends Fragment {
    public SelectMoodFragment() {
        // Required empty public constructor
    }

    FragmentSelectMoodBinding binding;
    private Mood[] mMoods = Data.getMoods();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSelectMoodBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Select Mood");
        ListView listView = binding.listView;
        MoodAdapter adapter = new MoodAdapter(getContext(), R.layout.list_item_mood, Arrays.asList(mMoods));
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                mListener.onMoodSelected(mMoods[position]);
            }
        });


        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.onMoodSelectionCancelled();
            }
        });
    }

    class MoodAdapter extends ArrayAdapter<Mood> {

        public MoodAdapter(@NonNull Context context, int resource, @NonNull List<Mood> objects) {
            super(context, resource, objects);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            ListItemMoodBinding mBinding;

            if(convertView == null) {
                mBinding = ListItemMoodBinding.inflate(getLayoutInflater(), parent, false);
                convertView = mBinding.getRoot();
                convertView.setTag(mBinding);
            } else {
                mBinding = (ListItemMoodBinding) convertView.getTag();
            }

            Mood mood = getItem(position);
            mBinding.imageViewMood.setImageResource(mood.getImageResourceId());
            mBinding.textViewMood.setText(mood.getName());

            return convertView;
        }
    }

    SelectMoodListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof SelectMoodListener) {
            mListener = (SelectMoodListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement SelectMoodListener");
        }
    }

    public interface SelectMoodListener {
        void onMoodSelected(Mood mood);
        void onMoodSelectionCancelled();
    }
}