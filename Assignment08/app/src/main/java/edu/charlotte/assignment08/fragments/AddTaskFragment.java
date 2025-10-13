package edu.charlotte.assignment08.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import edu.charlotte.assignment08.R;
import edu.charlotte.assignment08.databinding.FragmentAddTaskBinding;
import edu.charlotte.assignment08.models.Task;


/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AddTaskFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AddTaskFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public AddTaskFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment AddTaskFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static AddTaskFragment newInstance(String param1, String param2) {
        AddTaskFragment fragment = new AddTaskFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    public String selectedCategory;
    public String selectedPriority;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (selectedPriority != null && !selectedPriority.equals(binding.textViewPriority.getText().toString())) {
            binding.textViewPriority.setText(selectedPriority);
        }
        if (selectedCategory != null && !selectedCategory.equals(binding.textViewCategory.getText().toString())) {
            binding.textViewCategory.setText(selectedCategory);
        }

        binding.buttonSelectCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoSelectCategory();
            }
        });
        binding.buttonSelectPriority.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoSelectPriority();
            }
        });
        binding.buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (binding.editTextName.getText().toString().isEmpty()) {
                    Toast.makeText(getContext(), "Please enter a name", Toast.LENGTH_SHORT).show();
                } else if (binding.textViewPriority.getText().equals("N/A")) {
                    Toast.makeText(getContext(), "Please select a priority", Toast.LENGTH_SHORT).show();
                } else if (binding.textViewCategory.getText().equals("N/A")) {
                    Toast.makeText(getContext(), "Please select a category", Toast.LENGTH_SHORT).show();
                } else {
                    String prioStr = binding.textViewPriority.getText().toString();
                    int prio;
                    if (prioStr.equals("Very Low")) prio = 0;
                    else if (prioStr.equals("Low")) prio = 1;
                    else if (prioStr.equals("Medium")) prio = 2;
                    else if (prioStr.equals("High")) prio = 4;
                    else prio = 5;

                    Task task = new Task(binding.editTextName.getText().toString(),
                            binding.textViewCategory.getText().toString(),
                            prioStr, prio);
                    mListener.submitTask(task);
                }
            }
        });
    }

    FragmentAddTaskBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentAddTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    AddTaskListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (AddTaskListener) context;
    }

    public interface AddTaskListener {
        void gotoSelectPriority();
        void gotoSelectCategory();
        void submitTask(Task task);
    }
}