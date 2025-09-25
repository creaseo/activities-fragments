package edu.charlotte.fragments2;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import edu.charlotte.fragments2.databinding.FragmentHomeBinding;

public class HomeFragment extends Fragment {

    String eduStatus;

    public void setEduStatus(String edu) {
        this.eduStatus = edu;
    }

    public HomeFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    FragmentHomeBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
//        getActivity().setTitle("Home Fragment");

        if (eduStatus != null) {
            binding.eduTextView.setText(eduStatus);
        }
        binding.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = binding.editTextText.getText().toString();

                try {
                    double age = Double.valueOf(binding.editAge.getText().toString());

                    if (name.isEmpty()) {
                        Toast.makeText(getActivity(), "Enter Name", Toast.LENGTH_SHORT).show();
                    } else {
                        Profile profile = new Profile(name, age);
                        mListener.sendProfile(profile);
                    }
                } catch (NumberFormatException ex) {
                    Toast.makeText(getActivity(), "Enter Age", Toast.LENGTH_SHORT).show();
                }

                mListener.sendUsername(name);
            }
        });

        binding.settingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoSettings();
            }
        });

        binding.buttonSetEd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoEdu();
            }
        });
    }

    HomeListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (HomeListener) context;
    }

    // define interface in fragment
    public interface HomeListener {
        void sendUsername(String username);
        void gotoSettings();
        void sendProfile(Profile profile);
        void gotoEdu();
    }
}