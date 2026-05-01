package com.example.gaminghub.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.gaminghub.Mgtn;
import com.example.gaminghub.Mrps;
import com.example.gaminghub.Mss;
import com.example.gaminghub.Mttt;
import com.example.gaminghub.databinding.FragmentHomeBinding;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment using view binding
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        // The root view is now accessible via binding.getRoot()
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.gtnpb.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), Mgtn.class);
            startActivity(intent);
        });

        binding.sspb.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), Mss.class);
            startActivity(intent);
        });

        binding.rpspb.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), Mrps.class);
            startActivity(intent);
        });

        binding.tttpb.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), Mttt.class);
            startActivity(intent);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
