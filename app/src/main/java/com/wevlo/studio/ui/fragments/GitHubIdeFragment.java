package com.wevlo.studio.ui.fragments;

import android.os.Bundle;
import android.os.Environment;
import android.view.*;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.wevlo.studio.databinding.FragmentGithubIdeBinding;
import com.wevlo.studio.utils.WevloStorage;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class GitHubIdeFragment extends Fragment {
    private FragmentGithubIdeBinding b;
    private WevloStorage st;

    private final ActivityResultLauncher<String[]> ksPicker = registerForActivityResult(
            new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null && getContext() != null) {
                    b.tvGhOutput.append("\n[Keystore] Imported: " + uri.getLastPathSegment());
                    Toast.makeText(getContext(), "Keystore imported!", Toast.LENGTH_SHORT).show();
                }
            });

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater i, @Nullable ViewGroup c, @Nullable Bundle s) {
        b = FragmentGithubIdeBinding.inflate(i, c, false);
        return b.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle s) {
        st = new WevloStorage(requireContext());
        b.etGhCode.setText("package com.wevlo.app;\n\nimport android.app.Activity;\nimport android.os.Bundle;\n\npublic class MainActivity extends Activity {\n    @Override\n    protected void onCreate(Bundle savedInstanceState) {\n        super.onCreate(savedInstanceState);\n    }\n}");

        b.btnDlKs.setOnClickListener(x -> {
            try {
                File f = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "wevlo_release.jks");
                try (FileOutputStream fos = new FileOutputStream(f)) {
                    fos.write(("Alias: wevlokey\nSeed: " + st.getKeystoreSeed()).getBytes(StandardCharsets.UTF_8));
                }
                Toast.makeText(getContext(), "Saved wevlo_release.jks to Downloads!", Toast.LENGTH_LONG).show();
            } catch (Exception ignored) {}
        });

        b.btnImpKs.setOnClickListener(x -> ksPicker.launch(new String[]{"*/*"}));
        b.btnRunBuild.setOnClickListener(x -> b.tvGhOutput.append("\n[Gradle] assembleRelease queued for v" + st.getVersionName() + " (#" + st.getVersionCode() + ")"));
    }
}
