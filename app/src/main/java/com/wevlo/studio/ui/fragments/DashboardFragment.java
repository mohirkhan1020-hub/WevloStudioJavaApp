package com.wevlo.studio.ui.fragments;

import android.os.Bundle;
import android.view.*;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.wevlo.studio.MainActivity;
import com.wevlo.studio.R;
import com.wevlo.studio.databinding.FragmentDashboardBinding;
import com.wevlo.studio.utils.WevloStorage;

public class DashboardFragment extends Fragment {
    private final ActivityResultLauncher<String[]> zipPicker = registerForActivityResult(
            new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null && getContext() != null) {
                    WevloStorage st = new WevloStorage(requireContext());
                    st.bumpVersion();
                    Toast.makeText(getContext(), "ZIP imported! Bumped to v" + st.getVersionName() + " (#" + st.getVersionCode() + ")", Toast.LENGTH_LONG).show();
                }
            });

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater i, @Nullable ViewGroup c, @Nullable Bundle s) {
        FragmentDashboardBinding b = FragmentDashboardBinding.inflate(i, c, false);
        WevloStorage st = new WevloStorage(requireContext());
        b.tvRepoVal.setText(st.getActiveRepo());
        b.tvVerVal.setText("v" + st.getVersionName() + "  •  Version Code: #" + st.getVersionCode());

        b.btnNewProj.setOnClickListener(v -> ((MainActivity) requireActivity()).openTab(R.id.tab_projects));
        b.btnImportZip.setOnClickListener(v -> zipPicker.launch(new String[]{"application/zip", "*/*"}));
        b.btnBuildApk.setOnClickListener(v -> ((MainActivity) requireActivity()).openTab(R.id.tab_gh_ide));
        return b.getRoot();
    }
}
