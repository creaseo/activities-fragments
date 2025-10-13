package edu.charlotte.assignment08.fragments;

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
import java.util.Comparator;

import edu.charlotte.assignment08.R;
import edu.charlotte.assignment08.databinding.FragmentTasksBinding;
import edu.charlotte.assignment08.databinding.TaskListItemBinding;
import edu.charlotte.assignment08.models.Task;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link TasksFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class TasksFragment extends Fragment {

    private ArrayList<Task> mTasks = new ArrayList<>();

    public TasksFragment() {
        // Required empty public constructor
    }
    public static TasksFragment newInstance() {
        TasksFragment fragment = new TasksFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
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
        Log.d("demo", "This ran!!!!");
        mTasks = mListener.getAllTasks();
        RecyclerView tasksRecyclerView = binding.recyclerView;
        tasksRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        TasksRecyclerViewAdapter adapter = new TasksRecyclerViewAdapter();
        tasksRecyclerView.setAdapter(adapter);

        binding.buttonClearAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.clearAllTasks();
                adapter.notifyDataSetChanged();
            }
        });
        binding.imageViewSortAsc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mTasks.sort(new Comparator<Task>() {
                    @Override
                    public int compare(Task o1, Task o2) {
                        return o1.getPriority() - o2.getPriority();
                    }
                });
                adapter.notifyDataSetChanged();
            }
        });
        binding.imageViewSortDesc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mTasks.sort(new Comparator<Task>() {
                    @Override
                    public int compare(Task o1, Task o2) {
                        return o2.getPriority() - o1.getPriority();
                    }
                });
                adapter.notifyDataSetChanged();
            }
        });
        binding.buttonAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoAddTask();
            }
        });
    }
    class TasksRecyclerViewAdapter extends RecyclerView.Adapter<TasksRecyclerViewAdapter.TasksViewHolder> {
        TaskListItemBinding taskListItemBinding;

        @NonNull
        @Override
        public TasksViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            taskListItemBinding = TaskListItemBinding.inflate(getLayoutInflater(), parent, false);
            return new TasksViewHolder(taskListItemBinding);
        }

        @Override
        public void onBindViewHolder(@NonNull TasksViewHolder holder, int position) {
            holder.mTask = mTasks.get(position);
            holder.setupTaskUI();
            holder.position = position;
        }

        @Override
        public int getItemCount() {
            return mTasks.size();
        }

        class TasksViewHolder extends RecyclerView.ViewHolder {
            TaskListItemBinding mTaskListItemBinding;
            Task mTask;
            int position;
            public TasksViewHolder(@NonNull TaskListItemBinding taskListItemBinding) {
                super(taskListItemBinding.getRoot());
                mTaskListItemBinding = taskListItemBinding;
                mTaskListItemBinding.imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.deleteTask(mTask);
                        notifyDataSetChanged();
                    }
                });
                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.gotoTaskDetails(mTask);
                    }
                });
            }
            public void setupTaskUI() {
                mTaskListItemBinding.textViewName.setText(mTask.getName());
                mTaskListItemBinding.textViewCategory.setText(mTask.getCategory());
                mTaskListItemBinding.textViewPriority.setText(mTask.getPriorityStr());
            }
        }
    }

    TasksListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (TasksListener) context;
    }

    //TODO: The interface for the TasksFragment
    public interface TasksListener{
        ArrayList<Task> getAllTasks();
        void clearAllTasks();
        void deleteTask(Task task);
        void gotoAddTask();
        void gotoTaskDetails(Task task);
    }
}