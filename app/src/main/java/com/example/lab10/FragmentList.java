package com.example.lab10;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;

public class FragmentList extends ListFragment {
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String[] dataStream = {
            "⚡ Neural Link Active",
            "🛡️ Firewall: Secure",
            "📡 Satellite Uplink: OK",
            "💾 Buffer Status: 88%",
            "🔋 Core Energy: Stable",
            "🛠️ System Maintenance",
            "🔍 Protocol Scanning...",
            "🚀 Propulsion Ready",
            "🌙 Night Mode Enabled",
            "✨ Quantum Sync: 100%"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_activated_1,
                dataStream
        );
        setListAdapter(adapter);
    }

    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        String item = (String) getListAdapter().getItem(position);
        Toast.makeText(getActivity(), "Accessing: " + item, Toast.LENGTH_SHORT).show();
    }
}