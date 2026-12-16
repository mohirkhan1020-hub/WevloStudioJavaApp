package com.wevlo.studio.ui.fragments;

import android.os.Bundle;
import android.view.*;
import android.widget.Toast;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.wevlo.studio.databinding.FragmentSettingsBinding;
import com.wevlo.studio.utils.WevloStorage;

public class SettingsFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater i, @Nullable ViewGroup c, @Nullable Bundle s) {
        FragmentSettingsBinding b = FragmentSettingsBinding.inflate(i, c, false);
        WevloStorage st = new WevloStorage(requireContext());
        b.etGhPat.setText(st.getGhToken());
        b.etGhUser.setText(st.getGhUser());
        b.etKsSeed.setText(st.getKeystoreSeed());
        b.btnSaveSettings.setOnClickListener(v -> {
            st.setGhToken(b.etGhPat.getText().toString().trim());
            st.setGhUser(b.etGhUser.getText().toString().trim());
            Toast.makeText(getContext(), "Settings saved!", Toast.LENGTH_SHORT).show();
        });
        return b.getRoot();
    }
}
