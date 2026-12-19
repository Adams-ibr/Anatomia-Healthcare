package com.hamaacademy.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.hamaacademy.app.R;

public class SupportFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_simple_text, container, false);
        
        TextView textView = view.findViewById(R.id.text_view);
        textView.setText("Support - Coming Soon\n\nContact support for help with the Anatomia platform.\n\nEmail: support@anatomia.co");
        
        return view;
    }
}
