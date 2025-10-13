package edu.charlotte.assignment08;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import edu.charlotte.assignment08.fragments.AddTaskFragment;
import edu.charlotte.assignment08.fragments.SelectCategoryFragment;
import edu.charlotte.assignment08.fragments.SelectPriorityFragment;
import edu.charlotte.assignment08.fragments.TaskDetailsFragment;
import edu.charlotte.assignment08.fragments.TasksFragment;
import edu.charlotte.assignment08.models.Data;
import edu.charlotte.assignment08.models.Task;

public class MainActivity extends AppCompatActivity implements TasksFragment.TasksListener, TaskDetailsFragment.TasksDetailsListener, AddTaskFragment.AddTaskListener, SelectPriorityFragment.PriorityListener, SelectCategoryFragment.CategoryListener {
    private ArrayList<Task> mTasks = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mTasks.addAll(Data.sampleTestTasks); //adding for testing

        getSupportFragmentManager().beginTransaction()
                .add(R.id.main, new TasksFragment())
                .commit();

    }

    @Override
    public ArrayList<Task> getAllTasks() {
        return mTasks;
    }

    @Override
    public void clearAllTasks() {
        mTasks.clear();
    }

    @Override
    public void deleteTask(Task task) {
        mTasks.remove(task);
    }

    @Override
    public void gotoAddTask() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new AddTaskFragment(), "add-task-fragment")
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void gotoTaskDetails(Task task) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, TaskDetailsFragment.newInstance(task))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void deleteTaskDetails(Task task) {
        mTasks.remove(task);
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void goBackToTasks() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void gotoSelectPriority() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectPriorityFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void gotoSelectCategory() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectCategoryFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void submitTask(Task task) {
        mTasks.add(task);
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void cancelPriority() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitPriority(String priority) {
        AddTaskFragment fragment = (AddTaskFragment) getSupportFragmentManager().findFragmentByTag("add-task-fragment");
        fragment.selectedPriority = priority;
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void cancelCategory() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitCategory(String cat) {
        AddTaskFragment fragment = (AddTaskFragment) getSupportFragmentManager().findFragmentByTag("add-task-fragment");
        fragment.selectedCategory = cat;
        getSupportFragmentManager().popBackStack();
    }
}