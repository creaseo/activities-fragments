package edu.charlotte.taskstabapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;

import edu.charlotte.taskstabapp.databinding.FragmentTasksBinding;
import edu.charlotte.taskstabapp.models.Task;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link TasksFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class TasksFragment extends Fragment {

    private static final String ARG_PARAM1 = "ARG_PARAM1";
    private static final String ARG_PARAM2 = "ARG_PARAM2";

    private ArrayList<Task> mTasks;

    private ArrayList<Task> filtered = new ArrayList<>();
    private int position;

    private int taskIndex = 0;

    public TasksFragment() {
        // Required empty public constructor
    }

    public void displayTask() {
        sortTasksByDate();
        int taskNumber = taskIndex + 1;
        Task currentTask = filtered.get(taskIndex);
        binding.textViewTaskName.setText(currentTask.getTitle());
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        String formatted = sdf.format(currentTask.getDate());
        binding.textViewTaskDate.setText(formatted);
        binding.textViewTaskPriority.setText(currentTask.getPriority());
        binding.textViewTaskOutOf.setText("Task " + taskNumber + " out of " + filtered.size());
    }
    public void showNextTask() {
        taskIndex = (taskIndex + 1) % filtered.size();
        displayTask();
    }

    public void showPrevTask() {
        taskIndex = (taskIndex - 1 + filtered.size()) % filtered.size();;
        displayTask();
    }

    public void sortTasksByDate() {
        Collections.sort(filtered, new Comparator<Task>() {
            @Override
            public int compare(Task t1, Task t2) {
                return t2.getDate().compareTo(t1.getDate());
            }
        });
    }

    public ArrayList<Task> filterTasks(ArrayList<Task> tasks, int position) {
        filtered.clear();
        if (position == 3) { // ALL
            return new ArrayList<>(mTasks);
        } else if (position == 2) { // HIGH
            for (Task task : tasks) {
                if (task.getPriority().equals("HIGH")) {
                    filtered.add(task);
                }
            }
            return filtered;
        } else if (position == 1) { // MED
            for (Task task : tasks) {
                if (task.getPriority().equals("MEDIUM")) {
                    filtered.add(task);
                }
            }
            return filtered;
        } else { // LOW
            for (Task task : tasks) { // LOW
                if (task.getPriority().equals("LOW")) {
                    filtered.add(task);
                }
            }
            return filtered;
        }
    }

    public static TasksFragment newInstance(ArrayList<Task> tasks, int position) {
        TasksFragment fragment = new TasksFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, tasks);
        args.putInt(ARG_PARAM2, position);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mTasks = (ArrayList<Task>) getArguments().getSerializable(ARG_PARAM1);
            position = getArguments().getInt(ARG_PARAM2);
        }
    }

    FragmentTasksBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentTasksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.d("demo", "Position: " + position);
        filtered = filterTasks(mTasks, position);

        if (filtered != null && !filtered.isEmpty()) {
            binding.textViewTasksCount.setText("You have " + filtered.size() + " tasks");
            displayTask();

        } else {
            binding.textViewTasksCount.setText("You have 0 tasks");
            binding.cardViewTask.setVisibility(View.INVISIBLE);
        }
        binding.imageViewNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showNextTask();
            }
        });
        binding.imageViewPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPrevTask();
            }
        });

    }
}