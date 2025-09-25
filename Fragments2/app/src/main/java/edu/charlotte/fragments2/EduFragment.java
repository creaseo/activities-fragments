package edu.charlotte.fragments2;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.charlotte.fragments2.databinding.FragmentEduBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link EduFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class EduFragment extends Fragment {

    public EduFragment() {
        // Required empty public constructor
    }

    FragmentEduBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentEduBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.submitEdu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.sendEduStatus(binding.eduStatus.getText().toString());
            }
        });
    }

    EduListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
    }

    public interface EduListener {
        void sendEduStatus(String edu);
    }
}