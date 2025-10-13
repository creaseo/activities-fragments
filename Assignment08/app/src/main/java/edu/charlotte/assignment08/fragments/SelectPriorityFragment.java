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
import edu.charlotte.assignment08.databinding.FragmentSelectPriorityBinding;
import edu.charlotte.assignment08.databinding.SelectionListItemBinding;
import edu.charlotte.assignment08.models.Data;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SelectPriorityFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SelectPriorityFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public SelectPriorityFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment SelectPriorityFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static SelectPriorityFragment newInstance(String param1, String param2) {
        SelectPriorityFragment fragment = new SelectPriorityFragment();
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
    FragmentSelectPriorityBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSelectPriorityBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        String[] priorities = Data.priorities;

        RecyclerView recyclerView = binding.recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        PriorityRecyclerViewAdapter adapter = new PriorityRecyclerViewAdapter(priorities);
        recyclerView.setAdapter(adapter);

        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancelPriority();
            }
        });
    }

    class PriorityRecyclerViewAdapter extends RecyclerView.Adapter<PriorityRecyclerViewAdapter.PriorityViewHolder> {

        SelectionListItemBinding binding;
        String[] priorities;
        public PriorityRecyclerViewAdapter(String[] prios) {
            this.priorities = prios;
        }

        @NonNull
        @Override
        public PriorityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            binding = SelectionListItemBinding.inflate(getLayoutInflater(), parent, false);
            return new PriorityViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull PriorityViewHolder holder, int position) {
            holder.mBinding.textView.setText(priorities[position]);
        }

        @Override
        public int getItemCount() {
            return priorities.length;
        }

        class PriorityViewHolder extends RecyclerView.ViewHolder {
            SelectionListItemBinding mBinding;
            public PriorityViewHolder(@NonNull SelectionListItemBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.submitPriority(mBinding.textView.getText().toString());
                    }
                });
            }
        }
    }

    PriorityListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (PriorityListener) context;
    }

    public interface PriorityListener {
        void cancelPriority();
        void submitPriority(String priority);
    }
}