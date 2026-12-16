package com.wevlo.studio.ui.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.wevlo.studio.databinding.FragmentProjectsBinding;

public class ProjectsFragment extends Fragment {
    @SuppressLint("SetJavaScriptEnabled")
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater i, @Nullable ViewGroup c, @Nullable Bundle s) {
        FragmentProjectsBinding b = FragmentProjectsBinding.inflate(i, c, false);
        b.wvPreviewBox.getSettings().setJavaScriptEnabled(true);
        b.wvPreviewBox.loadDataWithBaseURL(null, b.etProjHtml.getText().toString(), "text/html", "UTF-8", null);
        b.btnPreviewRun.setOnClickListener(v -> b.wvPreviewBox.loadDataWithBaseURL(null, b.etProjHtml.getText().toString(), "text/html", "UTF-8", null));
        return b.getRoot();
    }
}
